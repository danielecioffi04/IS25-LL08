package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class InvalidRotationException extends RuntimeException {
    public InvalidRotationException() {
        super("Invalid rotation parameter");
    }
}
