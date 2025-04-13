package it.polimi.galaxytrucker.Network.Server;

import it.polimi.galaxytrucker.Network.Server.Exceptions.InvalidServerPortException;
import it.polimi.galaxytrucker.Network.Utils.SocketWrapper;

import java.io.*;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Singleton server class. Creates connections with clients and creates the lobby
 *
 */

public class Server {
    private static Server instance;
    private ServerSocket serverSocket;
    private ArrayList<ClientHandler> clientHandlers;
    private ArrayList<Thread> clientThreads;
    private ExecutorService refuseConnections;
    private int numOfPlayers;
    private int port;
    private boolean everyoneConnected;

    private Server(){
        clientHandlers = new ArrayList<ClientHandler>();
        clientThreads = new ArrayList<Thread>();
        everyoneConnected = false;
    }

    public static Server getInstance(){
        if(instance == null){
            instance = new Server();
        }
        return instance;
    }

    public int getPort(){
        return port;
    }

    public void setPort(int port) {
        try {
            if((port < 1024 && port != 0) || port > 65535) throw new InvalidServerPortException();
            else this.port = port;
        } catch (InvalidServerPortException e) {
            e.handle();
        }
    }

    /**
     * Method that establishes connection with the first client, creates his clientHandler and starts it.
     * This client will choose how many players will be able to join the match.
     */
    public void establishConnection(){
        initializeServerSocket();
        try {
            SocketWrapper firstClientSocket = new SocketWrapper(serverSocket.accept());
            ClientHandler firstClientHandler = new ClientHandler(firstClientSocket, 0);
            clientHandlers.addFirst(firstClientHandler);
            Thread t = new Thread(clientHandlers.getFirst());
            clientThreads.addFirst(t);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        sendConnectionConfirmation(clientHandlers.getFirst().getSocketWrapper());
    }

    /**
     * Method that initializes the serverSocket, checks if the attribute port is valid, if not it sets it to 0
     * Setting the port to 0 means that the ServerSocket constructor automatically choses a port for the serverSocket obj
     */
    private void initializeServerSocket(){
        try {
            if((port < 1024 && port != 0) || port > 65535) throw new InvalidServerPortException();
            else serverSocket = new ServerSocket(this.port);
        } catch (InvalidServerPortException e) {
            e.handle();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if(port == 0) setPort(serverSocket.getLocalPort());
    }

    /**
     * Requests the number of players to the first Client, then it initializes all the
     * client handling threads and sockets
     */
    public void setPlayerNumber(){
        sendPlayerNumberRequest();
        ObjectInputStream in = clientHandlers.getFirst().getSocketWrapper().getIn();

        boolean ok = false;

        while(!ok){
            try {
                numOfPlayers= in.readInt();
                ok = true;
            } catch (Exception e) {
                sendPlayerNumberRequest();
            }
        }

        System.out.println("Requested game for "+numOfPlayers+" players");

        waitPlayers();
    }

    /**
     * Sends a playerNumber request to the first client that connects to server
     */
    private void sendPlayerNumberRequest(){
        ObjectOutputStream out = clientHandlers.getFirst().getSocketWrapper().getOut();
        try {
            out.writeUTF("request:getPlayerNumber");
            out.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Sends the confirmation to the client, if the server can't accept the connection due to the size of the lobby
     * it acceps it, communicates the refusal and then shuts the socket down.
     * @param socket socket to which the server is sending the confirmation
     */
    private void sendConnectionConfirmation(SocketWrapper socket){
        ObjectOutputStream out = socket.getOut();
        if(!everyoneConnected){
            try {
                out.writeUTF("connection:accepted");
                out.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        else{
            try {
                out.writeUTF("connection:refusedLobbyFull");
                out.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            try {
                socket.getSocket().close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Waits for players and creates n-1 ClientHandlers since the first one is already created and connected.
     * When all the clients are connected the server refuses all incoming connections
     */
    private void waitPlayers(){
        for(int i=0 ; i<numOfPlayers-1 ; i++){
            try {
                SocketWrapper client = new SocketWrapper(serverSocket.accept());
                ClientHandler newClientHandler = new ClientHandler(client, i+1);
                clientHandlers.addLast(newClientHandler);
                Thread t = new Thread(clientHandlers.getLast());
                clientThreads.addLast(t);
                sendConnectionConfirmation(clientHandlers.getLast().getSocketWrapper());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        everyoneConnected=true;
        System.out.println("Everyone connected, lobby is full.\n Any connection request will be refused");

        //Starts all client handlers
        clientThreads.forEach((e) -> {
            e.start();
        });

        refuseConnections = Executors.newCachedThreadPool();
        refuseConnections.submit(this::refuseIncomingConnections);
    }

    /**
     * Task executed by the Executors, listens on the chosen port and refuses connection.
     * It refuses connections by accepting them, sending a refusal message and then by closing the socket
     */
    private void refuseIncomingConnections(){
        while(true){
            SocketWrapper client;
            try {
                client = new SocketWrapper(serverSocket.accept());
                System.out.println("Client attempting to connect, refusing connection...");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            ObjectOutputStream out = client.getOut();

            try {
                out.writeUTF("connection:refusedLobbyFull");
                out.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            try {
                client.getSocket().close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Connection refused");
        }
    }

    public ServerSocket getServerSocket() {
        return serverSocket;
    }

    public void setServerSocket(ServerSocket serverSocket) {
        this.serverSocket = serverSocket;
    }

    public ArrayList<ClientHandler> getClientHandlers() {
        return clientHandlers;
    }

    public void setClientHandlers(ArrayList<ClientHandler> clientHandlers) {
        this.clientHandlers = clientHandlers;
    }

    public ArrayList<Thread> getClientThreads() {
        return clientThreads;
    }

    public void setClientThreads(ArrayList<Thread> clientThreads) {
        this.clientThreads = clientThreads;
    }

    public ExecutorService getRefuseConnections() {
        return refuseConnections;
    }

    public void setRefuseConnections(ExecutorService refuseConnections) {
        this.refuseConnections = refuseConnections;
    }

    public int getNumOfPlayers() {
        return numOfPlayers;
    }

    public void setNumOfPlayers(int numOfPlayers) {
        this.numOfPlayers = numOfPlayers;
    }

    public boolean isEveryoneConnected() {
        return everyoneConnected;
    }

    public void setEveryoneConnected(boolean everyoneConnected) {
        this.everyoneConnected = everyoneConnected;
    }
}
