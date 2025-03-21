package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Enums.CardType;

public abstract class Card {
    private final CardType type;
    private final String image;


    public Card(CardType type, String image) {
        this.type = type;
        this.image = image;
    }

    public abstract void effect();

    public CardType getType() {
        return type;
    }
}
