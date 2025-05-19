package it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class GetTileFromImageResponse extends Response {
    String tile;

    public GetTileFromImageResponse(String requestID, String tile) {
        super(requestID);
        this.tile = tile;
    }

    public String getTile() {
        return tile;
    }
}
