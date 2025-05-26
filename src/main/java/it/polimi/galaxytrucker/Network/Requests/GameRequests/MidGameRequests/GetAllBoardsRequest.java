package it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

import java.io.IOException;

public class GetAllBoardsRequest extends Request {
    @Override
    public Response handle(ClientHandler clientHandler) throws IOException {
        MidGameController midGameController = MidGameController.getInstance();
        return midGameController.getAllPlayerBoards(clientHandler, this);
    }
}
