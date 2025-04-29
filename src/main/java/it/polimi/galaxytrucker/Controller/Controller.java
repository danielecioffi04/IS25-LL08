package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;

public class Controller {
    private final Server server;
    private final ConnectionController connectionController;
    private final PlayerInfoController playerInfoController;

    public Controller(Server server) throws IOException, ClassNotFoundException {
        this.server = server;
        connectionController = new ConnectionController(server);
        playerInfoController = new PlayerInfoController(server);
    }

    public void start() throws IOException, ClassNotFoundException {
        connectionController.start();
    }
}
