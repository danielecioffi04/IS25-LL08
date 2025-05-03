package it.polimi.galaxytrucker.Network.Messages;

/**
 * Interface implemented by the listeners
 */
public interface MessageListener {
    void onMessageReceived(Message message);
}
