package it.polimi.galaxytrucker.Network.Messages;

import java.io.Serializable;
import java.util.UUID;

/**
 * Acknowledgement sent from the client when it receives a message
 */
public class MessageAcknowledgement implements Serializable {
    private UUID messageID;

    public MessageAcknowledgement(UUID messageID) {
        this.messageID = messageID;
    }

    public UUID getMessageID() {
        return messageID;
    }
}
