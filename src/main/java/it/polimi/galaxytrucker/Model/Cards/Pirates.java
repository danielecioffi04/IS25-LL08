package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.States.State;

import java.util.ArrayList;

public class Pirates extends Card{
    private final int firepowerRequirement;
    private final ArrayList<Meteor> meteors;
    private final int reward;
    private final int positionPenalty;

    public Pirates(CardLevel lvl, Boolean learning, CardType type, String image, int firepowerRequirement, ArrayList<Meteor> meteors, int reward, int positionPenalty) {
        super(learning, type, image, lvl);
        this.firepowerRequirement = firepowerRequirement;
        this.meteors = meteors;
        this.reward = reward;
        this.positionPenalty = positionPenalty;
    }

    @Override
    public void effect(Model model, State currentState) {

    }

    public int getFirepowerRequirement() {
        return firepowerRequirement;
    }

    public ArrayList<Meteor> getMeteors() {
        return meteors;
    }

    public int getReward() {
        return reward;
    }

    public int getPositionPenalty() {
        return positionPenalty;
    }

    @Override
    public String toString() {
        return "Pirates: " +
                "firepowerRequirement=" + firepowerRequirement +
                ", meteors=" + meteors +
                ", reward=" + reward +
                ", positionPenalty=" + positionPenalty +
                super.toString();
    }
}
