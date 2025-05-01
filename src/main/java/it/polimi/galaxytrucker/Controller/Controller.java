package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Network.Server.Server;

public abstract class Controller {
    private final Server server;

    public Controller(Server server){
        this.server = server;
    }

    public Server getServer() {
        return server;
    }
}
