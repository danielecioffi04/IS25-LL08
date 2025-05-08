package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.LobbyReadyMessage;
import it.polimi.galaxytrucker.Network.Messages.FixErrorsMessages.ErrorPhaseEndedMessage;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;

/**
 * MainController serves as the central control unit for handling the game's core phases and
 * managing the flow of communication between different controllers. It interacts with the server,
 * connection, ship-building, and error-checking controllers to execute the game's main sequence.
 */
public class MainController{
    private Server server;
    ConnectionController connectionController;
    ShipBuildingController shipBuildingController;
    FixErrorsController fixErrorsController;

    public MainController(Server server){
        this.server = server;
        connectionController = ConnectionController.getInstance(server);
    }

    public void setShipBuildingController(ShipBuildingController shipBuildingController) {
        this.shipBuildingController = shipBuildingController;
    }

    public void start() throws InterruptedException, IOException {
        waitForPlayers();
        System.out.println("Lobby created - Currently in shipPhase");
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