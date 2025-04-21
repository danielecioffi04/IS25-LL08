package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.States.State;

import java.util.HashMap;

public class AbandonedStation extends Card{
    private final int astronautRequirement;
    private final int penalty;
    private final HashMap<Color, Integer> reward;

    /**
     * @param astronautRequirement number of required astronauts
     * @param reward list of couple BoxColor - Quantity
     */
    public AbandonedStation(CardLevel lvl, Boolean learning, String image, CardType cardType, int astronautRequirement, int penalty, HashMap<Color, Integer> reward) {
        super(learning, cardType, image, lvl);
        this.astronautRequirement = astronautRequirement;
        this.penalty = penalty;
        this.reward = reward;
    }

    public int getPenalty() {
        return penalty;
    }

    public int getAstronautRequirement() {
        return astronautRequirement;
    }

    public HashMap<Color, Integer> getReward() {
        return reward;
    }

    @Override
    public void effect(Model model, State currentState) {
        //WIP
    }

    @Override
    public String toString() {
        return "AbandonedStation: " +
                "astronautRequirement=" + astronautRequirement +
                ", penalty=" + penalty +
                ", reward=" + reward +
                super.toString();
    }
}
