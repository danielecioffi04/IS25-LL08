package it.polimi.galaxytrucker.Network.Responses.ConnectionResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class IsMatchReadyResponse extends Response {
    private boolean ok;

    public IsMatchReadyResponse(boolean ok) {
        this.ok = ok;
    }

    public boolean isOk() {
        return ok;
    }
}
