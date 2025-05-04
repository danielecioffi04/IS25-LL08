package it.polimi.galaxytrucker.Network.Responses.GameResponses.FixErrorsResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class RemoveTileResponse extends Response {
    private final boolean ok;

    public RemoveTileResponse(String requestID, boolean ok) {
        super(requestID);
        this.ok = ok;
    }

    public boolean isOk() {
        return ok;
    }
}
