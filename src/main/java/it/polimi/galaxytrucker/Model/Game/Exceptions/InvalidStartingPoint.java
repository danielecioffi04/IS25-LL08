package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class InvalidStartingPoint extends RuntimeException {
    public InvalidStartingPoint() {
        super("Chosen starting point is occupied by another player");
    }
}
