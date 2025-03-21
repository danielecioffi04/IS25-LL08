package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Enums.CardType;
import it.polimi.galaxytrucker.Enums.Color;

import java.util.HashMap;

public class AbandonedStation extends Card{
    private final int requirement;
    private final int penalty;
    private final HashMap<Color, Integer> reward;

    /**
     * @param requirement number of required astronauts
     * @param reward list of couple BoxColor - Quantity
     */
    public AbandonedStation(String image, CardType cardType, int requirement, int penalty, HashMap<Color, Integer> reward) {
        super(cardType, image);
        this.requirement = requirement;
        this.penalty = penalty;
        this.reward = reward;
    }

    public int getRequirement() {
        return requirement;
    }

    public HashMap<Color, Integer> getReward() {
        return reward;
    }

    @Override
    public void effect() {
        //WIP
    }
}
