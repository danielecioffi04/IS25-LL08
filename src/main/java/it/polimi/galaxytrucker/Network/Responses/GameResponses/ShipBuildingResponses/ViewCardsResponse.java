package it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

import java.util.ArrayList;

public class ViewCardsResponse extends Response {
    private final boolean ok;
    private final ArrayList<String> images;

    public ViewCardsResponse(String requestID, boolean ok, ArrayList<String> images) {
        super(requestID);
        this.ok = ok;
        this.images = images;
    }

    public boolean isOk() {
        return ok;
    }

    public ArrayList<String> getImages() {
        return images;
    }
}
