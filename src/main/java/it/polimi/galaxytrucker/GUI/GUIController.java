package it.polimi.galaxytrucker.GUI;

import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.MessageListener;

public abstract class GUIController implements MessageListener {
    private Client client;

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
        client.addMessageListener(this);
    }
}
