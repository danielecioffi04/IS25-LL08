package it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages;

import it.polimi.galaxytrucker.Network.Messages.Message;

public class HourglassUpdatedMessage extends Message {
    private final int remainingTime;

    public HourglassUpdatedMessage(int remainingTime) {
        this.remainingTime = remainingTime;
    }

    public int getRemainingTime() {
        return remainingTime;
    }
}
