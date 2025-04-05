package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Enums.CardLevel;
import it.polimi.galaxytrucker.Enums.CardType;
import it.polimi.galaxytrucker.Enums.Direction;
import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MeteorSwarm extends Card{
    private final ArrayList<Meteor> meteors;

    public MeteorSwarm(CardLevel lvl, Boolean learning, CardType type, String image, ArrayList<Meteor> meteors) {
        super(learning, type, image, lvl);
        this.meteors = meteors;
    }

    @Override
    public void effect() {

    }

    public ArrayList<Meteor> getMeteors() {
        return meteors;
    }

    @Override
    public String toString() {
        return "MeteorSwarm{" +
                "meteors=" + meteors +
                "} " + super.toString();
    }
}
