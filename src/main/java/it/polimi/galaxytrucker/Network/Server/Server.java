package it.polimi.galaxytrucker.Network.Server;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Utils.DataObject;
import it.polimi.galaxytrucker.Network.Utils.MessageIO;
import it.polimi.galaxytrucker.Network.Utils.SocketWrapper;
import it.polimi.galaxytrucker.Utils.ColorParser;
import it.polimi.galaxytrucker.View.GUI.Menu.LobbyInfo;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Server implements MessageIO {
    private final ServerSocket serverSocket;
    private final ArrayList<ClientHandler> clientHandlers;
    private final ArrayList<Thread> clientThreads;
    private boolean matchCreation = false; //true if someone is currently creating a match
    private LobbyInfo lobbyInfo = null;
    private int connectedPlayers = 0;
    private boolean refuseConnections = false;

    public Server(int port) throws IOException {
        this.clientThreads = new ArrayList<>();
        this.clientHandlers = new ArrayList<>();
        this.serverSocket = new ServerSocket(port);
    }

    public void handleFirstPlayerConnection() throws IOException, ClassNotFoundException {
        while(!matchCreation){
            Socket firstPlayerSocket = serverSocket.accept();
            ClientHandler clientHandler = new ClientHandler(this, connectedPlayers+1, firstPlayerSocket);
            SocketWrapper firstPlayerSocketWrapper = clientHandler.getSocketWrapper();

            DataObject connectionType = receiveDataObject(firstPlayerSocketWrapper);
            if(connectionType.getHeader().equals("createNewGame")){
                sendString(firstPlayerSocketWrapper, "ok");
                matchCreation = true;
                clientHandlers.add(clientHandler);
                connectedPlayers++;
            }
            else{
                sendString(firstPlayerSocketWrapper, "No match to join");
                firstPlayerSocket.close();
            }
        }
    }

    public void handleConnectionsDuringCreation() throws IOException, ClassNotFoundException {
        while(lobbyInfo == null){
            Socket socket = serverSocket.accept();

            //It is possible that while serverSocket.accept() lobbyInfo has changed
            if(lobbyInfo != null){
                ClientHandler clientHandler = new ClientHandler(this, connectedPlayers+1, socket);
                sendString(clientHandler.getSocketWrapper(), "ok");
                connectedPlayers++;
                clientHandlers.add(clientHandler);
                return;
            }

            SocketWrapper socketWrapper = new SocketWrapper(socket);

            DataObject connectionType = receiveDataObject(socketWrapper);

            sendString(socketWrapper, "Someone is creating a match");
            socket.close();
        }
    }

    public void handleLobbyInfo() throws IOException, ClassNotFoundException {
        SocketWrapper socketWrapper = clientHandlers.getFirst().getSocketWrapper();

        DataObject dataObject = receiveDataObject(socketWrapper);
        this.lobbyInfo = (LobbyInfo) dataObject.getBody();
        clientHandlers.getFirst().setUsername(lobbyInfo.getUsername());
        clientHandlers.getFirst().setColor(ColorParser.parseString(lobbyInfo.getColorChoice()));

        sendBoolean(socketWrapper, true);
    }

    public void acceptConnections() throws IOException, ClassNotFoundException {
        int playerNumber = lobbyInfo.getPlayers();

        while(connectedPlayers < playerNumber){
            Socket socket = serverSocket.accept();
            ClientHandler clientHandler = new ClientHandler(this, connectedPlayers+1, socket);
            SocketWrapper socketWrapper = clientHandler.getSocketWrapper();

            DataObject dataObject = receiveDataObject(socketWrapper);
            if(dataObject.getHeader().equals("createNewGame")){
                sendString(socketWrapper, "A match has already been created");
                socket.close();
            }
            else{
                sendString(socketWrapper, "ok");
                connectedPlayers++;
                clientHandlers.add(clientHandler);
            }
        }
    }

    public void refuseConnections() throws IOException {
        refuseConnections = true;

        while(refuseConnections){
            Socket socket = serverSocket.accept();
            SocketWrapper socketWrapper = new SocketWrapper(socket);
            sendString(socketWrapper, "Lobby is full");
            socket.close();
        }
    }

    public boolean checkUsername(String username){
        for(ClientHandler c : clientHandlers){
            if(c.getUsername().equals(username)) return false;
        }

        return true;
    }

    public boolean checkColor(String colorString){
        Color color = ColorParser.parseString(colorString);
        for(ClientHandler c : clientHandlers){
            if(c.getColor() == color) return false;
        }

        return true;
    }

    public void handleUserInfos() throws InterruptedException {
        ArrayList<Thread> tempThreads = new ArrayList<>();
        for(ClientHandler c : clientHandlers){
            Thread t = new Thread(()->{
                try {
                    c.receiveUserInfo();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
            tempThreads.add(t);
            t.start();
        }

        for(Thread t : tempThreads){
            t.join();
        }
    }

    public void startHandlers(){
        for(ClientHandler clientHandler : clientHandlers){
            Thread t = new Thread(clientHandler);
            clientThreads.add(t);
            t.start();
        }
    }



}
