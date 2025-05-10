package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class InvalidTileToActivate extends RuntimeException {
    public InvalidTileToActivate() {
        super("Invalid tile trying to be activated");
    }
}
