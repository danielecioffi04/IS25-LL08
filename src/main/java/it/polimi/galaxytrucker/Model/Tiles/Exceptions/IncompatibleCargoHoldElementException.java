package it.polimi.galaxytrucker.Model.Tiles.Exceptions;

public class IncompatibleCargoHoldElementException extends RuntimeException {
    public IncompatibleCargoHoldElementException() {
        super("Trying to add incompatible cargo element in cargo hold");
    }
}
