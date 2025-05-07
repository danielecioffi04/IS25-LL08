package it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

import java.util.ArrayList;

public class ViewDiscardedTilesResponse extends Response {
    private final ArrayList<String> images;

    public ViewDiscardedTilesResponse(String requestID, ArrayList<String> images) {
        super(requestID);
        this.images = images;
    }

    public ArrayList<String> getImages() {
        return images;
    }
}
