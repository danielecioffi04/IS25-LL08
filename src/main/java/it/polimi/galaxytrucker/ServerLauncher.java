package it.polimi.galaxytrucker;

import it.polimi.galaxytrucker.Server.Server;

public class ServerLauncher {
    public static void main(String[] args) {
        Server server = Server.getInstance();
        server.setPort(Integer.parseInt(args[0]));
        server.establishConnection();
        server.setPlayerNumber();
    }
}