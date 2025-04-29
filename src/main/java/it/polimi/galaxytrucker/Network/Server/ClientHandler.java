package it.polimi.galaxytrucker.Network.Server;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Utils.DataObject;
import it.polimi.galaxytrucker.Network.Utils.MessageIO;
import it.polimi.galaxytrucker.Network.Utils.SocketWrapper;
import it.polimi.galaxytrucker.Utils.ColorParser;

import java.io.IOException;
import java.net.Socket;

public class ClientHandler implements Runnable, MessageIO {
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

    public void receiveUserInfo() throws IOException {
        String username = receiveString(socketWrapper);
        String color = receiveString(socketWrapper);

        boolean usernameCondition = server.checkUsername(username);
        boolean colorCondition = server.checkColor(color);

        if(usernameCondition && colorCondition){
            sendString(socketWrapper, "ok");
            return;
        }

        if(!usernameCondition && !colorCondition) sendString(socketWrapper, "Username and color already taken");
        else if(!usernameCondition) sendString(socketWrapper, "Username already taken");
        else sendString(socketWrapper, "Color already taken");
    }

    @Override
    public void run() {
        while(!Thread.interrupted()){
            //Handle request
        }
    }
}
