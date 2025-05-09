package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class AcceptRewardResponse extends Response {
    private boolean ok;

    public AcceptRewardResponse(String requestID, boolean ok) {
        super(requestID);
        this.ok = ok;
    }

    public boolean isOk() {
        return ok;
    }
}
