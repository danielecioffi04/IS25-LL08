package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Enums.CardLevel;
import it.polimi.galaxytrucker.Enums.CardType;

public abstract class Card {
    private final boolean learning;
    private final CardType type;
    private final String image;
    private final CardLevel level;


    public Card(boolean learning, CardType type, String image, CardLevel level) {
        this.learning = learning;
        this.type = type;
        this.image = image;
        this.level = level;
    }

    public boolean isLearning() {
        return learning;
    }

    public String getImage() {
        return image;
    }

    public abstract void effect();

    public CardType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Card{" +
                "learning=" + learning +
                ", type=" + type +
                ", image='" + image + '\'' +
                ", level=" + level +
                "}\n";
    }
}
