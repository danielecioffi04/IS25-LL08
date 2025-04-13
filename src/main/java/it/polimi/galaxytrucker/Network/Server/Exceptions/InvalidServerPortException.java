package it.polimi.galaxytrucker.Network.Server.Exceptions;

import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;
import java.net.ServerSocket;

public class InvalidServerPortException extends Exception{
    public InvalidServerPortException(){
        System.out.println("Trying to set an invalid ServerSocket port.\n Port must be between 1024 and 65535");
    }

    public void handle() {
        Server server = Server.getInstance();
        System.out.println("Automatically choosing a correct port");
        server.setPort(0);
        try {
            server.setServerSocket(new ServerSocket(0));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Chosen port: " + server.getServerSocket().getLocalPort());//If the port is set to 0 then the ServerSocket class automatically choses a port
    }


}
