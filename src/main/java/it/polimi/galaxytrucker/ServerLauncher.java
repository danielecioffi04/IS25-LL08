package it.polimi.galaxytrucker;

import it.polimi.galaxytrucker.Controller.Controller;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;

public class ServerLauncher {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Server server = new Server(Integer.parseInt(args[0]));
        Controller controller = new Controller(server);
        controller.start();
    }
}