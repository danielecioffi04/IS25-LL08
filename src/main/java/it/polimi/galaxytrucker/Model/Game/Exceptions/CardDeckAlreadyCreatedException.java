package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class CardDeckAlreadyCreatedException extends RuntimeException {
    public CardDeckAlreadyCreatedException() {
        super("CardDeck instance already created");
    }
}
