package it.polimi.galaxytrucker.Model.Tiles.Exceptions;

public class NoBatteryToRemoveException extends RuntimeException {
    public NoBatteryToRemoveException() {
        super("There's no battery to remove");
    }
}
