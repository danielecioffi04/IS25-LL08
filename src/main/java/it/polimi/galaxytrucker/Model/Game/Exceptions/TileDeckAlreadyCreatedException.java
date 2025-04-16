package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class TileDeckAlreadyCreatedException extends RuntimeException {
    public TileDeckAlreadyCreatedException() {
        super("TileDeck instance already created");
    }
}
