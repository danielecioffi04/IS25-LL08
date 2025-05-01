package it.polimi.galaxytrucker.Network.Server;

import it.polimi.galaxytrucker.Controller.ConnectionController;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.LobbyReadyMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Utils.NetworkIO;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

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

    private void acceptConnections() throws IOException {
        ConnectionController.getInstance(this);

        while(true){
            Socket socket = serverSocket.accept();
            ClientHandler clientHandler = new ClientHandler(this, currentId++, socket);
            clientHandlers.add(clientHandler);
        }
    }

    public void broadcastMessage(Message message) throws IOException {
        for(ClientHandler c : clientHandlers){
            System.out.println(c.getUsername());
            boolean response = c.sendMessage(message);
            if(!response) System.err.println("Client didn't receive the message");
        }
    }

    public static boolean isUsernameTaken(String username){
        for(ClientHandler c : clientHandlers){
            if(c.getUsername() != null && c.getUsername().equals(username)) return true;
        }

        return false;
    }

    public static boolean isColorTaken(Color color){
        for(ClientHandler c : clientHandlers){
            if(c.getColor() == color) return true;
        }

        return false;
    }
}
