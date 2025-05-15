package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Board;
import it.polimi.galaxytrucker.Model.Game.Exceptions.EmptyCellException;
import it.polimi.galaxytrucker.Model.Game.Exceptions.ReserveComponentsAlreadyFull;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Model.Tiles.Cabin;
import it.polimi.galaxytrucker.Model.Tiles.CentralCabin;
import it.polimi.galaxytrucker.Model.Tiles.Tile;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.FixErrorsRequests.EndFixingRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.FixErrorsRequests.RemoveTileRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.PlaceTileRequest;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.FixErrorsResponses.EndFixingResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.FixErrorsResponses.RemoveTileResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.ReserveComponentResponse;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;
import it.polimi.galaxytrucker.Network.Server.Server;

/**
 * FixErrorsController manages the game phase where players address mistakes on their boards. This class
 * implements functionality for modifying game boards, verifying errors, and coordinating the transition
 * to the next phase once all players have completed their tasks.
 */
public class FixErrorsController extends Controller {
    private static FixErrorsController instance;
    private Model model;
    private boolean checkErrorsEnded = false;
    private int readyPlayers=0;

    private FixErrorsController(Server server) {
        super(server);
        model = Model.instance(ConnectionController.getInstance().getMatchType(), Server.getPlayerInfos());
    }

    public static FixErrorsController getInstance(Server server) {
        if(instance == null) instance = new FixErrorsController(server);
        return instance;
    }

    public static FixErrorsController getInstance(){
        return instance;
    }

    public Model getModel() {
        return model;
    }

    public boolean isCheckErrorsEnded() {
        return checkErrorsEnded;
    }

    public Response removeTile(ClientHandler clientHandler, RemoveTileRequest request){
        Board board = model.getBoard(clientHandler.getUsername());
        Player target = model.findPlayer(clientHandler.getUsername());
        Tile targetTile = target.getBoard().getCells()[request.getRow()][request.getCol()];

        /**
         * if targetTile is a CentralCabin return false
         */
        if(targetTile instanceof CentralCabin && !(targetTile instanceof Cabin) && target.getColor() != Color.WHITE) return new RemoveTileResponse(request.getRequestID(), false);

        try{
            board.removeTile(request.getRow(), request.getCol());
        }catch(EmptyCellException e){
            return new RemoveTileResponse(request.getRequestID(), false);
        }

        target.setCredits(target.getCredits() - 1);
        return new RemoveTileResponse(request.getRequestID(), true);
    }

    public Response endFixing(ClientHandler clientHandler, EndFixingRequest request){
        Board board = model.getBoard(clientHandler.getUsername());

        boolean success = board.checkErrors();

        if(success) readyPlayers++;
        if(readyPlayers == ConnectionController.getInstance().getMaxPlayers()) checkErrorsEnded = true;

        return new EndFixingResponse(request.getRequestID(), success);
    }
}
