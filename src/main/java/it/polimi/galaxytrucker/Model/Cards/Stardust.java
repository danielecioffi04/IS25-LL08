package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Enums.CardLevel;
import it.polimi.galaxytrucker.Enums.CardType;

public class Stardust extends Card{
    public Stardust(CardLevel lvl, Boolean learning, CardType type, String image) {
        super(learning, type, image, lvl);
    }

    @Override
    public void effect() {

    }

    @Override
    public String toString() {
        return "Stardust{} " + super.toString();
    }
}
