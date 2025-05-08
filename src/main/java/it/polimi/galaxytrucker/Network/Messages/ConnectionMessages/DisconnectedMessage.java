package it.polimi.galaxytrucker.Network.Messages.ConnectionMessages;

import it.polimi.galaxytrucker.Network.Messages.Message;

public class DisconnectedMessage extends Message {
    private String cause;

    public DisconnectedMessage(String cause) {
        this.cause = cause;
    }

    public String getCause() {
        return cause;
    }
}
