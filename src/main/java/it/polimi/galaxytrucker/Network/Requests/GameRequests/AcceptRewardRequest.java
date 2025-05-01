package it.polimi.galaxytrucker.Network.Requests.GameRequests;

import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class AcceptRewardRequest extends Request {
    public AcceptRewardRequest() {
        super();
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        return null;
    }
}
