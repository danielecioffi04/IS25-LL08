package it.polimi.galaxytrucker.Network.Messages.MidGameMessages;

import it.polimi.galaxytrucker.Network.Messages.Message;

public class NewCardDrawnMessage extends Message {
    private final String image;

    public NewCardDrawnMessage(String image) {
        this.image = image;
    }

    public String getImage() {
        return image;
    }
}
