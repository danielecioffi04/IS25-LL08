package it.polimi.galaxytrucker.Model.Cards;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.States.State;

public class AbandonedShip extends Card{
    private final int astronautRequirement;
    private final int reward;
    private final int positionPenalty;

    public AbandonedShip(CardLevel lvl, Boolean learning, String image, CardType cardType, int astronautRequirement, int reward, int positionPenalty) {
        super(learning, cardType, image, lvl);
        this.astronautRequirement = astronautRequirement;
        this.reward = reward;
        this.positionPenalty = positionPenalty;
    }

    public int getAstronautRequirement() {
        return astronautRequirement;
    }

    public int getReward() {
        return reward;
    }

    public int getPositionPenalty() {
        return positionPenalty;
    }

    @Override
    public void effect(Model model, State currentState) {

    }

    @Override
    public String toString() {
        return "AbandonedShip: " +
                "astronautRequirement=" + astronautRequirement +
                ", reward=" + reward +
                ", positionPenalty=" + positionPenalty +
                super.toString();
    }
}
