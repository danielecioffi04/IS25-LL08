package it.polimi.galaxytrucker.Model.Tiles.Exceptions;

public class InvalidGoodsToRemoveException extends RuntimeException {
    public InvalidGoodsToRemoveException() {
        super("Trying to remove invalid number of goods from cargoHold");
    }
}
