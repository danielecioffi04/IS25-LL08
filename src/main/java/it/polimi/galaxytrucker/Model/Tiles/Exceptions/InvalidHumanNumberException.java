package it.polimi.galaxytrucker.Model.Tiles.Exceptions;

public class InvalidHumanNumberException extends RuntimeException {
    public InvalidHumanNumberException() {
        super("Invalid n_humans");
    }
}
