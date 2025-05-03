package it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class DrawTileResponse extends Response {
    private final String tileImage;

    public DrawTileResponse(String requestID, String tileImage) {
        super(requestID);
        this.tileImage = tileImage;
    }

    public String getTileImage() {
        return tileImage;
    }
}
