package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class PlayerAlreadyInsertedInCardboardException extends RuntimeException {
    public PlayerAlreadyInsertedInCardboardException() {
        super("Player is already in cardboard");
    }
}
