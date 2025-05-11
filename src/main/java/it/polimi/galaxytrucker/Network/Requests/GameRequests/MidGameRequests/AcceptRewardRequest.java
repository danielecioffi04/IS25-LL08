package it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.AcceptRewardResponse;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class AcceptRewardRequest extends Request {
    private boolean accepted;

    public AcceptRewardRequest(String image, boolean accepted) {
        this.accepted = accepted;
    }

    public boolean isAccepted() {
        return accepted;
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        MidGameController midGameController = MidGameController.getInstance();
        return midGameController.acceptReward(clientHandler, this);
    }
}
