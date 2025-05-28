package it.polimi.galaxytrucker.Network.Client;

import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Messages.MessageAcknowledgement;
import it.polimi.galaxytrucker.Network.Messages.MessageListener;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Utils.NetworkIO;
import it.polimi.galaxytrucker.Network.Utils.SocketWrapper;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;

/**
 * The Client class represents a network client that communicates with a server.
 * This class implements the NetworkIO interface, providing the functionality for sending and receiving
 * messages and requests over the network. It supports handling both synchronous responses and
 * asynchronous messages from the server.
 *
 * The Client class maintains a list of message listeners to notify when new messages
 * are received asynchronously. It also utilizes a map to manage pending requests and
 * their corresponding responses.
 */
public class Client implements NetworkIO {
    private final ConcurrentHashMap<String, CompletableFuture<Response>> pendingRequests;
    private final List<MessageListener> listeners = new CopyOnWriteArrayList<>();
    private SocketWrapper socketWrapper;

    public Client(String hostname, int port) throws IOException {
        Socket dataSocket  = new Socket(hostname, port);
        this.socketWrapper = new SocketWrapper(dataSocket);
        pendingRequests = new ConcurrentHashMap<>();

        startListenerThread();
    }

    /**
     * Thread that listens to asynchronous requests
     */
    private void startListenerThread() {
        Thread listener = new Thread(() -> {
            try {
                while (true) {
                    /**
                     * Received object can be Response or Message and has to be handled differently
                     */
                    Object obj = receiveObject(this.socketWrapper);

                    if (obj instanceof Response) {
                        handleResponse((Response) obj);
                    } else if (obj instanceof Message) {
                        handleMessage((Message) obj);
                    } else {
                        System.err.println("Unknown message received: " + obj);
                    }
                }
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e){
                try {
                    System.out.println("closing socket...");
                    socketWrapper.getSocket().close();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                sendDisconnectionMessage();
            }
        });

        listener.setDaemon(true);
        listener.start();
    }

    /**
     * Sends request to Server and waits for the response
     * @param request request to be sent
     * @return response
     *
     */
    public Response sendRequest(Request request) throws IOException {
        final int MAX_RETRIES = 5;
        final long TIMEOUT_MS = 1000;

        String requestId = request.getRequestID();
        CompletableFuture<Response> future = pendingRequests.computeIfAbsent(
                request.getRequestID(), k -> new CompletableFuture<>()
        );

        for (int i = 0; i < MAX_RETRIES; i++) {
            try {
                //System.out.println("Sending request attempt " + (i + 1) + "/" + MAX_RETRIES + " for ID: " + requestId);
                sendRequest(this.socketWrapper, request);

                // Aspetta TIMEOUT_MS, ma se già completato, ritorna subito
                return future.get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
            } catch (TimeoutException e) {
                System.err.println("Timeout waiting for response ID: " + requestId + ". Retrying...");
                if (future.isDone()) {
                    // risposta arrivata tra un ciclo e l’altro
                    return future.join();
                }
            } catch (ExecutionException e) {
                System.err.println("Execution error on response ID: " + requestId + ": " + e.getCause());
                break;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.err.println("Timeout retries exhausted. Waiting indefinitely for last chance for ID: " + requestId);
        try {
            return future.get(); // aspetta indefinitamente dopo i retry
        } catch (InterruptedException | ExecutionException e) {
            System.err.println("Final wait failed for ID: " + requestId);
            return null;
        }
    }

    /**
     * Adds a listener object (a GUI Controller) that listens to async messages
     * @param listener
     */
    public void addMessageListener(MessageListener listener) {
        listeners.add(listener);
    }

    /**
     * Removes a listener
     * @param listener
     */
    public void removeMessageListener(MessageListener listener){
        listeners.remove(listener);
    }

    /**
     * Completes the corresponding future
     * @param response
     */
    private void handleResponse(Response response) {
        //System.out.println("handling response " + response.getRequestID());
        CompletableFuture<Response> future = pendingRequests.get(response.getRequestID());
        if (future != null) {
            if (future.complete(response)) {
                //System.out.println("Response received and processed for ID: " + response.getRequestID());
                pendingRequests.remove(response.getRequestID());
            } else {
                System.err.println("Response for ID: " + response.getRequestID() + " received but future already completed.");
            }
        } else {
            System.err.println("Unwanted response: " + response + " for ID: " + response.getRequestID() + ". No pending request found.");
        }
    }

    /**
     * Handles an incoming message received from the server.
     * This method sends an acknowledgment back to the server
     * to confirm receipt of the message and notifies all registered
     * listeners about the received message.
     *
     * @param message the incoming message to handle. It is an instance of {@code Message}.
     * @throws IOException if an I/O error occurs while sending the acknowledgment.
     */
    private void handleMessage(Message message) throws IOException {
        sendMessageAck(this.socketWrapper, new MessageAcknowledgement(message.getMessageId()));
        //System.out.println(message + " Ack inviato");
        for (MessageListener listener : listeners) {
            listener.onMessageReceived(message);
        }
    }

    /**
     * Notifies all registered message listeners about the client's disconnection.
     *
     * This method iterates over the list of registered {@link MessageListener} instances
     * and invokes their {@code onMessageReceived} method with a new {@link DisconnectedMessage}
     * indicating that the client has disconnected.
     *
     * The {@link DisconnectedMessage} includes a cause message describing the disconnection
     * ("Client Disconnected").
     */
    private void sendDisconnectionMessage(){
        for(MessageListener listener : listeners){
            listener.onMessageReceived(new DisconnectedMessage("Client Disconnected"));
        }
    }
}