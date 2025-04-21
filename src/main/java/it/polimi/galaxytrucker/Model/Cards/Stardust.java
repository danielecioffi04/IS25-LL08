package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.States.State;

public class Stardust extends Card{
    public Stardust(CardLevel lvl, Boolean learning, CardType type, String image) {
        super(learning, type, image, lvl);
    }

    @Override
    public void effect(Model model, State currentState) {

    }

    @Override
    public String toString() {
        return "Stardust: " + super.toString();
    }
}
