package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class CellNotAvailableException extends RuntimeException {
    public CellNotAvailableException() {
        super("Cell not available");
    }
}
