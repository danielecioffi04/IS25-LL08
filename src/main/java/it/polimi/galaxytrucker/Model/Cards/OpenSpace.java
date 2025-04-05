package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Enums.CardLevel;
import it.polimi.galaxytrucker.Enums.CardType;

public class OpenSpace extends Card{
    public OpenSpace(CardLevel lvl, Boolean learning, CardType type, String image) {
        super(learning, type, image, lvl);
    }

    @Override
    public void effect() {

    }

    @Override
    public String toString() {
        return "OpenSpace{} " + super.toString();
    }
}
