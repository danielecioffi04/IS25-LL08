package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Enums.CardType;
import it.polimi.galaxytrucker.Enums.Direction;

import java.util.HashMap;
import java.util.List;

public class Pirates extends Card{
    private final int firepowerRequirement;
    private final List<HashMap<Direction, Boolean>> meteors;
    private final int reward;
    private final int positionPenalty;

    public Pirates(CardType type, String image, int firepowerRequirement, List<HashMap<Direction, Boolean>> meteors, int reward, int positionPenalty) {
        super(type, image);
        this.firepowerRequirement = firepowerRequirement;
        this.meteors = meteors;
        this.reward = reward;
        this.positionPenalty = positionPenalty;
    }

    @Override
    public void effect() {

    }

    public int getFirepowerRequirement() {
        return firepowerRequirement;
    }

    public List<HashMap<Direction, Boolean>> getMeteors() {
        return meteors;
    }

    public int getReward() {
        return reward;
    }

    public int getPositionPenalty() {
        return positionPenalty;
    }
}
