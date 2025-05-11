package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class UseDoubleCannonResponse extends Response {
    private final boolean ok;

    public UseDoubleCannonResponse(String requestID, boolean ok) {
        super(requestID);
        this.ok = ok;
    }

    public boolean isOk() {
        return ok;
    }
}
