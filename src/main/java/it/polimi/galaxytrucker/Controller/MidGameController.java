package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Model.Game.Board;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.FixErrorsRequests.EndFixingRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetBoardRequest;
import it.polimi.galaxytrucker.Network.Requests.Utils.TileWrapper;
import it.polimi.galaxytrucker.Network.Responses.MidGameResponses.GetBoardResponse;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;
import it.polimi.galaxytrucker.Network.Server.Server;

public class MidGameController extends Controller {
    private static MidGameController instance;
    private Model model;
    private boolean midGameEnded = false;

    private MidGameController(Server server) {
        super(server);
        model = Model.instance(ConnectionController.getInstance().getMatchType(), Server.getPlayerInfos());
    }

    public static MidGameController getInstance(Server server) {
        if(instance == null) instance = new MidGameController(server);
        return instance;
    }

    public static MidGameController getInstance() {
        return instance;
    }

    public Model getModel() {
        return model;
    }

    public boolean isMidGameEnded() {
        return midGameEnded;
    }

    public Response getBoard(ClientHandler clientHandler, GetBoardRequest request){
        Board board = model.getBoard(clientHandler.getUsername());
        TileWrapper[][] tiles = new TileWrapper[13][13];

        for(int i = 0; i < 13; i++){
            for(int j = 0; j < 13; j++){
                if(board.getCells()[i][j] != null){
                    tiles[i][j] = new TileWrapper(board.getCells()[i][j].getImage(), board.getCells()[i][j].getRotation());
                }
            }
        }

        return new GetBoardResponse(request.getRequestID(), tiles);
    }
}
