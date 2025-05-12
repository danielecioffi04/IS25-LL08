package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class EngineAlreadyActive extends RuntimeException {
    public EngineAlreadyActive() {
        super("Engine already activated");
    }
}
