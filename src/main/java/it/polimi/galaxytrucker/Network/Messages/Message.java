package it.polimi.galaxytrucker.Network.Messages;

import java.io.Serializable;
import java.util.UUID;

/**
 * Message abstract class. Objects of this class are sent aynchrounously from the server.
 */
public abstract class Message implements Serializable {
    private final UUID messageId = UUID.randomUUID();

    public UUID getMessageId() {
        return messageId;
    }
}
