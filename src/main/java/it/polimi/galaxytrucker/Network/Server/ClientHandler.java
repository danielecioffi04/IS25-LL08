package it.polimi.galaxytrucker.Network.Server;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Utils.NetworkIO;
import it.polimi.galaxytrucker.Network.Utils.SocketWrapper;

import java.io.IOException;
import java.net.Socket;

public class ClientHandler implements Runnable, NetworkIO {
    private final Server server;
    private final int ID;
    private String username;
    private Color color;
    private final SocketWrapper socketWrapper;

    public ClientHandler(Server server, int ID, Socket socket) {
        this.server = server;
        this.ID = ID;
        this.socketWrapper = new SocketWrapper(socket);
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

    public boolean sendMessage(Request request) throws IOException {
        sendRequest(this.socketWrapper, request);
        return receiveBoolean(this.socketWrapper);
    }

    @Override
    public void run() {
        try {
            while (true) {
                try {
                    Request request = receiveRequest(this.socketWrapper);
                    if (request == null) {
                        // Null indicates the client disconnected or an error occurred
                        break;
                    }
                    Response response = request.handle(this);
                    sendResponse(this.socketWrapper, response);
                } catch (IOException | ClassNotFoundException e) {
                    System.err.println("Error while handling client request: " + e.getMessage());
                    break; // Exit loop on exception
                }
            }
        } finally {
            // Ensure cleanup resources on disconnection
            try {
                System.out.println("Closing connection for client ID: " + this.ID);
                this.socketWrapper.getSocket().close();
            } catch (IOException e) {
                System.err.println("Error closing socket for client ID: " + this.ID + " - " + e.getMessage());
            }
        }
    }
}
