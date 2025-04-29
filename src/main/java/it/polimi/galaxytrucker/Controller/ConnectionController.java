package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;

public class ConnectionController {
    private Server server;

    public ConnectionController(Server server){
        this.server = server;
    }

    public void start() throws IOException, ClassNotFoundException {
        server.handleFirstPlayerConnection();

        Thread lobbyInfoThread = new Thread(()->{
            try {
                server.handleLobbyInfo();
            } catch (IOException | ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        });
        lobbyInfoThread.start();

        server.handleConnectionsDuringCreation();
        server.acceptConnections();
    }


}
