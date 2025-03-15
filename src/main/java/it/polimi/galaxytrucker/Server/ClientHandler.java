package it.polimi.galaxytrucker.Server;

import it.polimi.galaxytrucker.Utils.RequestHandler;
import it.polimi.galaxytrucker.Utils.SocketWrapper;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class ClientHandler implements Runnable, RequestHandler {
    private int clientNumber;
    private SocketWrapper socketWrapper;
    private final Map<String, Runnable> voidMethodMap;

    public ClientHandler(SocketWrapper socketWrapper, int clientNumber){
        this.socketWrapper = socketWrapper;
        this.clientNumber = clientNumber;
        voidMethodMap = new HashMap<>();
    }

    /**
     * Handles client requests
     */
    @Override
    public void run() {
        System.out.println("Client #"+ clientNumber + ": running");
        ObjectOutputStream out = socketWrapper.getOut();

        //Activate client
        try {
            out.writeUTF("request:initializeSendRequestExecutor");
            out.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        messageListener(this);
    }

    public void handleResponse(String response){
        System.out.println("Client #" + clientNumber +": "+response);
    }

    public int getClientNumber() {
        return clientNumber;
    }

    public void setClientNumber(int clientNumber) {
        this.clientNumber = clientNumber;
    }

    public Map<String, Runnable> getVoidMethodMap() {
        return voidMethodMap;
    }

    public SocketWrapper getSocketWrapper() {
        return socketWrapper;
    }
}
