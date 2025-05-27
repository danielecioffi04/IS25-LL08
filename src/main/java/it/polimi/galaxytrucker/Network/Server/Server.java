package it.polimi.galaxytrucker.Network.Server;

import it.polimi.galaxytrucker.Controller.ConnectionController;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages.HourglassUpdatedMessage;
import it.polimi.galaxytrucker.Network.Utils.NetworkIO;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Accepts connections, endpoint to all clientHandlers infos and can broadcast messages
 */
public class Server implements NetworkIO {
    private final ServerSocket serverSocket;
    private int currentId = 0;
    private static ArrayList<ClientHandler> clientHandlers;

    public Server(int port) throws IOException {
        this.serverSocket = new ServerSocket(port);
        this.clientHandlers = new ArrayList<>();
        Thread acceptConnectionThread = new Thread(() -> {
            try {
                acceptConnections();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        acceptConnectionThread.start();
    }

    /**
     * Thread that listens to connections and accepts them.
     * Careates the connectionController instance once this method is called
     */
    private void acceptConnections() throws IOException {
        ConnectionController.getInstance(this);

        while(true){
            Socket socket = serverSocket.accept();
            ClientHandler clientHandler = new ClientHandler(this, currentId++, socket);
            clientHandlers.add(clientHandler);
        }
    }

    /**
     * Sends a message to all clients
     * @param message message to broadcast
     */
    public void broadcastMessage(Message message) throws IOException {
        for(ClientHandler c : clientHandlers){
            boolean response = c.sendMessage(message);
            if(!response){
                for(int i=0 ; i<5 && !response; i++){
                    try {
                        Thread.sleep(200);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.err.println("Client "+ c.getID() +" didn't receive the message, sending again...");
                    response = c.sendMessage(message);
                }
                if(!response){
                    System.err.println("Server Crashed");
                    for(ClientHandler c1 : clientHandlers){
                        c1.getSocketWrapper().getSocket().close();
                    }
                }
            }
        }
    }

    /**
     * checks if username is already taken
     * @param username
     * @return
     */
    public static boolean isUsernameTaken(String username){
        for(ClientHandler c : clientHandlers){
            if(c.getUsername() != null && c.getUsername().equals(username)) return true;
        }

        return false;
    }

    /**
     * checks is color is already taken
     * @param color
     * @return
     */
    public static boolean isColorTaken(Color color){
        for(ClientHandler c : clientHandlers){
            if(c.getColor() == color) return true;
        }

        return false;
    }

    public static void removeHandler(ClientHandler c){
        clientHandlers.remove(c);
    }

    public static void sendMessageToUser(String username, Message message) throws IOException {
        for(ClientHandler c : clientHandlers){
            if(c.getUsername().equals(username)){
                boolean response = c.sendMessage(message);
                if(!response){
                    for(int i=0 ; i<5 && !response; i++){
                        try {
                            Thread.sleep(200);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        System.err.println("Client "+ c.getID() +" didn't receive the message, sending again...");
                        response = c.sendMessage(message);
                    }
                    if(!response){
                        System.err.println("Server Crashed");
                        for(ClientHandler c1 : clientHandlers){
                            c1.getSocketWrapper().getSocket().close();
                        }
                    }
                }
            }
        }
    }

    public static HashMap<String, Color> getPlayerInfos(){
        HashMap<String, Color> result = new HashMap<>();

        for(ClientHandler c : clientHandlers){
            if(c.getUsername() != null) result.put(c.getUsername(), c.getColor());
        }

        return result;
    }
}
