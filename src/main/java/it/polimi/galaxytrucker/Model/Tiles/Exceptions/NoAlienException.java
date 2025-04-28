package it.polimi.galaxytrucker.Model.Tiles.Exceptions;

public class NoAlienException extends RuntimeException {
    public NoAlienException() {
        super("No alien to remove");
    }
}
