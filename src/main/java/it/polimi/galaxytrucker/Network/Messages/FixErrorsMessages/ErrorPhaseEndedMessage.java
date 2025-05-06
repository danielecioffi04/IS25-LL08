package it.polimi.galaxytrucker.Network.Messages.FixErrorsMessages;

import it.polimi.galaxytrucker.Network.Messages.Message;

/**
 * Represents a message broadcasted to all clients when the error-checking phase
 * in the game lifecycle has ended.
 *
 * This message is sent by the server to notify all connected clients that the
 * phase for checking errors has concluded and to possibly signal the start of
 * the next phase or process in the game.
 *
 * This class extends the abstract `Message` class, which encapsulates common
 * functionality for messages sent asynchronously from the server.
 */
public class ErrorPhaseEndedMessage extends Message {
}
