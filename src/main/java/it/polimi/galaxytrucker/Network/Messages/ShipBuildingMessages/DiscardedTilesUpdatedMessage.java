package it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages;

import it.polimi.galaxytrucker.Network.Messages.Message;

import java.util.ArrayList;

public class DiscardedTilesUpdatedMessage extends Message {
    private final ArrayList<String> images;

    public DiscardedTilesUpdatedMessage(ArrayList<String> images) {
        this.images = images;
    }

    public ArrayList<String> getImages() {
        return images;
    }
}
