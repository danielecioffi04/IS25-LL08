package it.polimi.galaxytrucker.Model.Tiles.Exceptions;

public class InvalidBatterySlotsException extends RuntimeException {
    public InvalidBatterySlotsException() {
        super("Invalid battery slots");
    }
}
