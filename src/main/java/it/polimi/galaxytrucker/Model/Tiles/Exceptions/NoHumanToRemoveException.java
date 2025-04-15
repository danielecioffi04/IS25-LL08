package it.polimi.galaxytrucker.Model.Tiles.Exceptions;

public class NoHumanToRemoveException extends RuntimeException {
    public NoHumanToRemoveException() {
        super("No human to remove");
    }
}
