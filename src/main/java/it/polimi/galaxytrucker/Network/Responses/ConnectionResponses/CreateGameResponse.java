package it.polimi.galaxytrucker.Network.Responses.ConnectionResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class CreateGameResponse extends Response {
    private final boolean ok;

    public CreateGameResponse(String requestID, boolean ok) {
        super(requestID);
        this.ok = ok;
    }

    public boolean isOk() {
        return ok;
    }
}
