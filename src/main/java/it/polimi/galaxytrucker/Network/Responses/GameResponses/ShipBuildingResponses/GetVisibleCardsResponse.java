package it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

import java.util.ArrayList;

public class GetVisibleCardsResponse extends Response {
    private final ArrayList<String> images;

    public GetVisibleCardsResponse(String requestID, ArrayList<String> images) {
        super(requestID);
        this.images = images;
    }

    public ArrayList<String> getImages() {
        return images;
    }
}
