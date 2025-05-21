package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.LobbyReadyMessage;
import it.polimi.galaxytrucker.Network.Messages.FixErrorsMessages.ErrorPhaseEndedMessage;
import it.polimi.galaxytrucker.Network.Messages.FixErrorsMessages.ErrorPhaseStartedMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.MidGameEndedMessage;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;

/**
 * MainController serves as the central control unit for handling the game's core phases and
 * managing the flow of communication between different controllers. It interacts with the server,
 * connection, ship-building, and error-checking controllers to execute the game's main sequence.
 */
public class MainController{
    private Server server;
    private ConnectionController connectionController;
    private ShipBuildingController shipBuildingController;
    private FixErrorsController fixErrorsController;
    private MidGameController midGameController;
    private EndGameController endGameController;
    private Model model;

    public MainController(Server server) throws IOException {
        this.server = server;
        connectionController = ConnectionController.getInstance(server);
    }

    public void start() throws InterruptedException, IOException {
        waitForPlayers();
        waitForShipPhase();
        assignPlayerStartingPoints();
        fillBoards();
        waitForCheckErrorsPhase();
        waitForMidGame();
    }

    private void waitForPlayers() throws InterruptedException, IOException {
        while(!connectionController.isMatchReady()){
            Thread.sleep(500);
        }
    }

    private void waitForShipPhase() throws InterruptedException, IOException {
        shipBuildingController = ShipBuildingController.getInstance(server);
        fixErrorsController = FixErrorsController.getInstance(server);
        server.broadcastMessage(new LobbyReadyMessage());
        shipBuildingController.startShipPhase();
        while(!shipBuildingController.isShipPhaseEnded()){
            Thread.sleep(500);
        }
    }

    private void assignPlayerStartingPoints(){
        model = ShipBuildingController.getInstance().getModel();
        Cardboard cardboard = model.getCardboard();
        for(Player p : model.getPlayers()){
            if(p.getPosition() == null) cardboard.insertInRandomPoisition(p);
        }
    }

    private void fillBoards(){
        for(Player p : model.getPlayers()){
            p.getBoard().fillShip();
        }
    }

    private void waitForCheckErrorsPhase() throws InterruptedException, IOException {
        midGameController = MidGameController.getInstance(server);
        endGameController = EndGameController.getInstance(server);
        shipBuildingController.broadcastMessageLater(new ErrorPhaseStartedMessage());
        while(!fixErrorsController.isCheckErrorsEnded()){
            Thread.sleep(500);
        }
        fixErrorsController.broadcastMessageLater(new ErrorPhaseEndedMessage());
    }

    private void waitForMidGame() throws InterruptedException, IOException {
        while(!midGameController.isMidGameEnded()){
            Thread.sleep(500);
            if(model.getCardboard().getOrderedPlayers().size() == 0  || model.getCardDeck().getTravelDeck().size() == 0){
                midGameController.setMidGameEnded(true);
            }
        }
        server.broadcastMessage(new MidGameEndedMessage());
    }
}
