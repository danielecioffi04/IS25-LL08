package it.polimi.galaxytrucker.Network.Client;

import it.polimi.galaxytrucker.Network.Utils.RequestHandler;
import it.polimi.galaxytrucker.Network.Utils.SocketWrapper;

import java.io.*;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Client implements Runnable, RequestHandler {
    private SocketWrapper socketWrapper;
    private String hostname;
    private int port;
    private final Map<String, Runnable> voidMethodMap;
    private ExecutorService sendReqExecutor;

    /**
     * Creates object then calls connect() to connect to the server
     * @param hostname IP address on which the server has been created and the client needs to connect
     * @param port Server port
     */
    public Client(String hostname, int port){
        this.hostname = hostname;
        this.port = port;
        connect();
        voidMethodMap = new HashMap<>();
        voidMethodMap.put("getPlayerNumber", this::getPlayerNumber);
        voidMethodMap.put("initializeSendRequestExecutor", this::initializeSendRequestExecutor);
    }

    /**
     * Connects to server
     */
    public void connect(){
        Socket sock;
        try {
            sock = new Socket(hostname, port);
        } catch (IOException e) {
            System.out.println("Invalid hostname:port. Aborting connection");
            return;
        }
        this.socketWrapper = new SocketWrapper(sock);

        ObjectInputStream in = socketWrapper.getIn();
        try {
            String response = in.readUTF();
            if(response.contains("connection:refused")){
                System.out.println("Connection refused, server message: "+response);
                socketWrapper.getSocket().close();
            }
            else {
                System.out.println("Connection accepted");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Starts client thread calls messageListener() to catch server messages
     */
    @Override
    public void run() {
        messageListener(this);
    }

    public void handleResponse(String response){
        System.out.println("Response: " + response);
    }

    /**
     * Method that sends a request to the server
     */
    public void sendRequests(){
        System.out.println("Can send requests");
        Scanner stdIn = socketWrapper.getStdIn();
        ObjectOutputStream out = socketWrapper.getOut();

        while(!socketWrapper.getSocket().isClosed()){

            String message = stdIn.nextLine();
            try {
                out.writeUTF(message);
                out.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Sends the number of players that the game lobby is allowed to accept
     */
    public void getPlayerNumber(){
        ObjectOutputStream out = socketWrapper.getOut();
        Scanner stdIn = socketWrapper.getStdIn();
        System.out.println("Insert the maximum amount of players allowed (number must be between 2 and 4):");
        int lobbySize = stdIn.nextInt();
        stdIn.nextLine(); //Consumes the leftover \n char
        try {
            out.writeInt(lobbySize);
            out.flush();
            System.out.println("Message sent to server");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Executor that permits the client to send aynchronous requests to the server
     */
    public void initializeSendRequestExecutor(){
        System.out.println("initializing...");
        sendReqExecutor = Executors.newCachedThreadPool();
        sendReqExecutor.submit(this::sendRequests);
    }

    public SocketWrapper getSocketWrapper() {
        return socketWrapper;
    }

    public void setSocketWrapper(SocketWrapper socketWrapper) {
        this.socketWrapper = socketWrapper;
    }

    public Map<String, Runnable> getVoidMethodMap() {
        return voidMethodMap;
    }

    public String getHostname() {
        return hostname;
    }

    public void setHostname(String hostname) {
        this.hostname = hostname;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }
}
