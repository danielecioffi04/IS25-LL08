package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class InvalidTileInsertionException extends RuntimeException {
    public InvalidTileInsertionException() {
        super("Connector is already connected");
    }
}
