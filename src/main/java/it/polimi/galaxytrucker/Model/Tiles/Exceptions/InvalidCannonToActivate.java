package it.polimi.galaxytrucker.Model.Tiles.Exceptions;

public class InvalidCannonToActivate extends RuntimeException {
    public InvalidCannonToActivate() {
        super("Specified cannon is not double, therefore it cannot be activated");
    }
}
