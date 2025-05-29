package it.polimi.galaxytrucker.Network.Server;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Messages.MessageAcknowledgement;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Utils.NetworkIO;
import it.polimi.galaxytrucker.Network.Utils.SocketWrapper;

import java.io.IOException;
import java.net.Socket;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/**
 * Class that handles a single client connection. It receives requests and satisfies them
 */
public class ClientHandler implements NetworkIO {
    private final Server server;
    private final int ID;
    private final SocketWrapper socketWrapper;
    private String username;
    private Color color;
    private final ConcurrentHashMap<String, Response> processedRequestsCache = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<UUID, CompletableFuture<Boolean>> pendingAcks = new ConcurrentHashMap<>();

    public ClientHandler(Server server, int ID, Socket socket) {
        this.server = server;
        this.ID = ID;
        this.socketWrapper = new SocketWrapper(socket);
        startListenerThread();
    }


    public Server getServer() {
        return server;
    }

    public int getID() {
        return ID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public SocketWrapper getSocketWrapper() {
        return socketWrapper;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Method that sends a message to the client
     * @param message message object to be sent
     * @return acknowledgement
     */
    public boolean sendMessage(Message message) throws IOException {
        UUID id = message.getMessageId();
        CompletableFuture<Boolean> ackFuture = new CompletableFuture<>();

        pendingAcks.put(id, ackFuture);

        // Timeout di 2 secondi
        ackFuture.orTimeout(2, TimeUnit.SECONDS);

        sendMessage(this.socketWrapper, message);

        try {
            ackFuture.join(); // aspetta l'ACK
            return true;
        } catch (CompletionException e) {
            System.err.println("Timeout for message: " + id);
            return false;
        } finally {
            pendingAcks.remove(id);
        }
    }

    /**
     * Thread that listens to async requests
     */
    private void startListenerThread() {
        Thread listener = new Thread(() -> {
            try {
                while (true) {
                    Object obj = receiveObject(this.socketWrapper);

                    if (obj instanceof Request) {
                        handleRequest((Request) obj);
                    } else if (obj instanceof MessageAcknowledgement ack) {
                        UUID ackId = ack.getMessageID();
                        CompletableFuture<Boolean> future = pendingAcks.get(ackId);
                        if (future != null) {
                            future.complete(true);
                        } else {
                            System.err.println("ACK ricevuto ma nessun future trovato per: " + ackId);
                        }
                    } else {
                        System.err.println("Unknown message received: " + obj);
                    }
                }
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Client "+getID()+" disconnected, removing player from match");
                Server.removeHandler(this);
                if(Model.instance() != null){
                    if(username != null){
                        Model.instance().removePlayer(username);
                        if(MidGameController.getInstance() != null) {
                            try {
                                MidGameController.getInstance().updatePositions();
                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            }
                        }
                    }
                }
            }
        });

        listener.setDaemon(true);
        listener.start();
    }

    /**
     * Handles an incoming request from the client by processing it and sending back a response.
     *
     * @param request the request object sent by the client. It encapsulates the data and
     *                logic necessary to generate an appropriate response based on the server's state.
     */
    private void handleRequest(Request request) throws IOException {
        String requestID = request.getRequestID();

        // Controlla se la richiesta è già stata elaborata
        if (processedRequestsCache.containsKey(requestID)) {
            System.out.println("Duplicate request received, sending cached response for ID: " + requestID);
            sendResponse(this.socketWrapper, processedRequestsCache.get(requestID));
            return;
        }

        Response response = request.handle(this);
        processedRequestsCache.put(requestID, response); // Memorizza la risposta nella cache
        sendResponse(this.socketWrapper, response);
    }
}
