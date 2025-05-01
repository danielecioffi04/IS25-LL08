package it.polimi.galaxytrucker.Network.Requests.ConnectionRequests;

import it.polimi.galaxytrucker.Controller.ConnectionController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class IsMatchReadyRequest extends Request {

    @Override
    public Response handle(ClientHandler clientHandler) {
        ConnectionController connectionController = ConnectionController.getInstance();
        return connectionController.isMatchReadyResponse();
    }
}
