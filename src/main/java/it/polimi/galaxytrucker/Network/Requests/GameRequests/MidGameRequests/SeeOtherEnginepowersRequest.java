package it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class SeeOtherEnginepowersRequest extends Request {
    public SeeOtherEnginepowersRequest() {
        super();
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        MidGameController midGameController = MidGameController.getInstance();
        return midGameController.seeOtherEnginePowers(clientHandler, this);
    }
}
