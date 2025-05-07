package it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages;

import it.polimi.galaxytrucker.Network.Messages.Message;

/**
 * Represents a message that provides an update about the remaining time left in the hourglass.
 * This message is intended to be sent asynchronously from the server to notify clients of the updated time.
 */
public class HourglassUpdatedMessage extends Message {
    private final int remainingTime;

    public HourglassUpdatedMessage(int remainingTime) {
        this.remainingTime = remainingTime;
    }

    public int getRemainingTime() {
        return remainingTime;
    }
}
