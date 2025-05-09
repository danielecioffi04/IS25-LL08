package it.polimi.galaxytrucker.Network.Messages.ConnectionMessages;

import it.polimi.galaxytrucker.Network.Messages.Message;

/**
 * Represents a message indicating that a disconnection has occurred.
 *
 * This message is sent asynchronously from the server to notify the client
 * about a disconnection event. It encapsulates the cause of the disconnection,
 * allowing the client to take appropriate actions, such as transitioning to
 * a disconnection scene or notifying the user.
 *
 * Extends the abstract Message class, functioning as part of the framework
 * for server-client communication in the application.
 */
public class DisconnectedMessage extends Message {
    private String cause;

    public DisconnectedMessage(String cause) {
        this.cause = cause;
    }

    public String getCause() {
        return cause;
    }
}
