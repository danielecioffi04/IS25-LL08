package it.polimi.galaxytrucker.Model.Cards;
import it.polimi.galaxytrucker.Enums.CardType;

public class AbandonedShip extends Card{
    private final int astronautRequirement;
    private final int reward;
    private final int positionPenalty;

    public AbandonedShip(String image, CardType cardType, int astronautRequirement, int reward, int positionPenalty) {
        super(cardType, image);
        this.astronautRequirement = astronautRequirement;
        this.reward = reward;
        this.positionPenalty = positionPenalty;
    }

    @Override
    public void effect() {

    }
}
