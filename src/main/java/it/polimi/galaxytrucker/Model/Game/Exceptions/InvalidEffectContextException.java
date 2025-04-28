package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class InvalidEffectContextException extends RuntimeException {
    public InvalidEffectContextException() {
        super("Invalid effectContext passed to effect");
    }
}
