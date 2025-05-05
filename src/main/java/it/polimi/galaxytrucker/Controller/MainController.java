package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.LobbyReadyMessage;
import it.polimi.galaxytrucker.Network.Messages.FixErrorsMessages.ErrorPhaseEndedMessage;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;

public class MainController{
    private Server server;
    ConnectionController connectionController;
    ShipBuildingController shipBuildingController;
    FixErrorsController fixErrorsController;

    public MainController(Server server) throws IOException {
        this.server = server;
        connectionController = ConnectionController.getInstance(server);
        shipBuildingController = ShipBuildingController.getInstance(server);
    }

    public void start() throws InterruptedException, IOException {
        waitForPlayers();
        waitForShipPhase();
        waitForCheckErrorsPhase();
    }

    public void waitForPlayers() throws InterruptedException, IOException {
        while(!connectionController.isMatchReady()){
            Thread.sleep(500);
        }
        server.broadcastMessage(new LobbyReadyMessage());
        shipBuildingController = ShipBuildingController.getInstance(server);
    }

    public void waitForShipPhase() throws InterruptedException, IOException {
        shipBuildingController.startShipPhase();
        while(!shipBuildingController.isShipPhaseEnded()){
            Thread.sleep(500);
        }
    }

    public void waitForCheckErrorsPhase() throws InterruptedException, IOException {
        while(!fixErrorsController.isCheckErrorsEnded()){
            Thread.sleep(500);
        }
        server.broadcastMessage(new ErrorPhaseEndedMessage());
    }
}
