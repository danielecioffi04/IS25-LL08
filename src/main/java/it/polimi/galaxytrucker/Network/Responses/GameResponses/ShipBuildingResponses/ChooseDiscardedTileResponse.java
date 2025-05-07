package it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class ChooseDiscardedTileResponse extends Response {
    private final boolean ok;

    public ChooseDiscardedTileResponse(String requestID, boolean ok) {
        super(requestID);
        this.ok = ok;
    }

    public boolean isOk() {
        return ok;
    }
}
