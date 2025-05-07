package it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages;

import it.polimi.galaxytrucker.Network.Messages.Message;

import java.util.ArrayList;

/**
 * Represents a message sent from the server to notify clients that the list
 * of discarded tiles has been updated. This message contains the new updated
 * list of images representing the currently pickable tiles.
 *
 * Objects of this class are sent asynchronously during the game to inform
 * clients about changes in the available discarded tiles.
 */
public class DiscardedTilesUpdatedMessage extends Message {
    private final ArrayList<String> images;

    public DiscardedTilesUpdatedMessage(ArrayList<String> images) {
        this.images = images;
    }

    public ArrayList<String> getImages() {
        return images;
    }
}
