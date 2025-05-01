package it.polimi.galaxytrucker.Network.Requests.GameRequests;

import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class AcceptRewardRequest extends Request {
    private boolean accepted;
    private String image;

    public AcceptRewardRequest(String image, boolean accepted) {
        this.accepted = accepted;
        this.image = image;
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        return null;
    }
}
