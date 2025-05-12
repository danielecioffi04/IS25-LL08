package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class InvalidEngineToActivate extends RuntimeException {
    public InvalidEngineToActivate() {
        super("Specified engine is not double, therefore it cannot be activated");
    }
}
