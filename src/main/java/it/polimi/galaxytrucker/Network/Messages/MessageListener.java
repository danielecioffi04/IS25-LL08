package it.polimi.galaxytrucker.Network.Messages;

import java.io.IOException;

/**
 * Interface implemented by the listeners
 */
public interface MessageListener {
    void onMessageReceived(Message message);
}
