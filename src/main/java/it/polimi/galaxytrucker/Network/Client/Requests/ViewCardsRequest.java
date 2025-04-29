package it.polimi.galaxytrucker.Network.Client.Requests;

import java.util.ArrayList;

public class ViewCardsRequest {
    private ArrayList<String> images;

    public ViewCardsRequest(ArrayList<String> images) {
        this.images = images;
    }

    public ArrayList<String> getImages() {
        return images;
    }
}
