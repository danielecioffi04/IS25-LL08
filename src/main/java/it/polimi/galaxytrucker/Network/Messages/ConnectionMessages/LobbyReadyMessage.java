package it.polimi.galaxytrucker.Network.Messages.ConnectionMessages;

import it.polimi.galaxytrucker.Network.Messages.Message;

/**
 * Represents a message indicating that the lobby is ready to proceed to the next stage.
 * This message is sent asynchronously from the server to notify clients that all players
 * have joined the lobby and the game can transition to the next phase.
 *
 * It is primarily used in the server-client communication to signal the game's readiness
 * for the subsequent stages, such as transitioning to the game board or other game phases.
 *
 * Extends the abstract Message class, functioning within the communication framework designed
 * for server-client interactions.
 */
public class LobbyReadyMessage extends Message {
}
