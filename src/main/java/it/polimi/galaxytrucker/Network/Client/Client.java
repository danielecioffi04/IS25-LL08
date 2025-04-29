package it.polimi.galaxytrucker.Network.Client;

import it.polimi.galaxytrucker.Network.Utils.DataObject;
import it.polimi.galaxytrucker.Network.Utils.SocketWrapper;
import it.polimi.galaxytrucker.Network.Utils.MessageIO;
import it.polimi.galaxytrucker.View.GUI.Menu.LobbyInfo;

import java.io.IOException;
import java.net.Socket;

public class Client implements MessageIO {
    private final String hostname;
    private final int port;
    private SocketWrapper socketWrapper;

    public Client(String hostname, int port) throws IOException {
        this.hostname = hostname;
        this.port = port;
    }

    public String createNewGame() throws IOException {
        Socket socket = new Socket(hostname, port);
        this.socketWrapper = new SocketWrapper(socket);

        DataObject obj = new DataObject("createNewGame", null);
        sendDataObject(this.socketWrapper, obj);

        String response = receiveString(socketWrapper);

        if(!response.equals("ok")){
            socket.close();
            this.socketWrapper = null;
        }

        return response;
    }

    public String joinGame() throws IOException {
        Socket socket = new Socket(hostname, port);
        this.socketWrapper = new SocketWrapper(socket);

        DataObject obj = new DataObject("joinGame", null);
        sendDataObject(this.socketWrapper, obj);

        String response = receiveString(socketWrapper);

        if(!response.equals("ok")){
            socket.close();
            this.socketWrapper = null;
        }

        return response;
    }

    public boolean sendLobbyInfo(LobbyInfo lobbyInfo) throws IOException {
        DataObject dataObject = new DataObject("lobbyInfo", lobbyInfo);

        sendDataObject(this.socketWrapper, dataObject);

        return receiveAck(this.socketWrapper);
    }

    public String sendUserData(String username, String color) throws IOException {
        sendString(socketWrapper, username);
        sendString(socketWrapper, color);

        return receiveString(socketWrapper);
    }



}
