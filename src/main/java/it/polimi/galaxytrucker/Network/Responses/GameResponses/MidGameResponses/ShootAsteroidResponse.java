package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class ShootAsteroidResponse extends Response {
    private final boolean ok;


    public ShootAsteroidResponse(String requestID, boolean ok) {
        super(requestID);
        this.ok = ok;
    }

    public boolean isOk() {
        return ok;
    }
}
