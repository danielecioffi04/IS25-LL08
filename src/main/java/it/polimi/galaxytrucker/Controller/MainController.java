package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.LobbyReadyMessage;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;

public class MainController{
    private Server server;
    ConnectionController connectionController;
    ShipBuildingController shipBuildingController;

    public MainController(Server server){
        this.server = server;
        connectionController = ConnectionController.getInstance(server);
        shipBuildingController = ShipBuildingController.getInstance(server); //DA LEVARE
    }

    public void start() throws InterruptedException, IOException {
        waitForPlayers();
        waitForShipPhase();
    }

    public void waitForPlayers() throws InterruptedException, IOException {
        while(!connectionController.isMatchReady()){
            Thread.sleep(500);
        }
        server.broadcastMessage(new LobbyReadyMessage());
        shipBuildingController = ShipBuildingController.getInstance(server);
    }

    public void waitForShipPhase() throws InterruptedException {
        while(!shipBuildingController.isShipPhaseEnded()){
            Thread.sleep(500);
        }
    }
}
