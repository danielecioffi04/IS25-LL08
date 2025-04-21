package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.States.State;

public abstract class Card {
    private final boolean learning;
    private final CardType type;
    private final String image;
    private final CardLevel level;
    private boolean consultable = false;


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

    public CardLevel getLevel() {
        return level;
    }

    public boolean isConsultable() {
        return consultable;
    }

    public void setConsultable(boolean consultable) {
        this.consultable = consultable;
    }

    public abstract void effect(Model model, State currentState);

    public CardType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "learning=" + learning +
                ", type=" + type +
                ", image='" + image + '\'' +
                ", level=" + level + "\n";
    }
}
