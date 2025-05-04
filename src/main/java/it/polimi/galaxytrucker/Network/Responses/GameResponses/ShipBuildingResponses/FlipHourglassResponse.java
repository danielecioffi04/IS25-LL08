package it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class FlipHourglassResponse extends Response {
    private final boolean ok;

    public FlipHourglassResponse(String requestID, boolean ok) {
        super(requestID);
        this.ok = ok;
    }

    public boolean isOk() {
        return ok;
    }
}
