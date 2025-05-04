package it.polimi.galaxytrucker.Network.Responses.GameResponses.FixErrorsResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class EndFixingResponse extends Response {
    private final boolean ok;

    public EndFixingResponse(String requestID, boolean ok) {
        super(requestID);
        this.ok = ok;
    }

    public boolean isOk() {
        return ok;
    }
}
