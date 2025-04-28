package it.polimi.galaxytrucker.Model.Tiles.Exceptions;

public class AlienAlreadyInCabinException extends RuntimeException {
    public AlienAlreadyInCabinException() {
        super("Alien already in cabin");
    }
}
