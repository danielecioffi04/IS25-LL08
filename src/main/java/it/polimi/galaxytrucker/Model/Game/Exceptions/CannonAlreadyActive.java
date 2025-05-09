package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class CannonAlreadyActive extends RuntimeException {
    public CannonAlreadyActive() {
        super("Cannon already activated");
    }
}
