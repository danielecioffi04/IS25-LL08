package it.polimi.galaxytrucker;

import it.polimi.galaxytrucker.Controller.MainController;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.LobbyReadyMessage;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;

public class ServerLauncher {
    public static void main(String[] args) throws IOException, ClassNotFoundException, InterruptedException {
        Server server = new Server(Integer.parseInt(args[0]));
        MainController mainController = new MainController(server);
        mainController.start();
    }
}