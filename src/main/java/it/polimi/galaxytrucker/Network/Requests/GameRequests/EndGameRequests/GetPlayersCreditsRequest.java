package it.polimi.galaxytrucker.Network.Requests.GameRequests.EndGameRequests;

import it.polimi.galaxytrucker.Controller.EndGameController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

import java.io.IOException;

public class GetPlayersCreditsRequest extends Request {
    @Override
    public Response handle(ClientHandler clientHandler) throws IOException {
        EndGameController endGameController = EndGameController.getInstance();
        return endGameController.getPlayersCredits(clientHandler, this);
    }
}
