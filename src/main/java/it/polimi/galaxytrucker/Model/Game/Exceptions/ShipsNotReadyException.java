package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class ShipsNotReadyException extends RuntimeException {
    public ShipsNotReadyException() {
        super("Ships are not ready - either some of them have not been built or some of them have errors");
    }
}
