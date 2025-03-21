package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Enums.CardType;

public abstract class Card {
    CardType type;

    public Card(CardType type) {
        this.type = type;
    }

    public abstract void effect();

    public CardType getType() {
        return type;
    }

    public void setType(CardType type) {
        this.type = type;
    }


}
