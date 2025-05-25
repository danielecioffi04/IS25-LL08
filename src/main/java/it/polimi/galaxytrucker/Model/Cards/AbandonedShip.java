package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidEffectContextException;
import it.polimi.galaxytrucker.Model.Game.Player;

/**
 * Represents the "Abandoned Ship" card in the game.
 * This card applies effects based on the astronaut requirement, reward,
 * and position penalty values. It extends the generic Card class and
 * overrides its effect application logic for specific gameplay scenarios.
 */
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

    /**
     * Applies the effect of the "Abandoned Ship" card to the target player.
     * The effect removes a specific number of crew members from the target's board,
     * adds a reward to the target's credits, and decreases the target's position on the game board.
     *
     * @param ctx The context in which this effect is applied, containing the target player
     *            and other necessary game state information. Must not be null, and must
     *            include a valid target player and Cardboard instance.
     * @throws InvalidEffectContextException If the context or required elements in the context are null.
     */
    @Override
    public void effect(EffectContext ctx) {
        Player target = ctx.getTarget();
        Cardboard cardboard = ctx.getCardboard();

        if(target == null || cardboard == null) throw new InvalidEffectContextException();

        boolean hasAstronauts = true;
        for (int i = 0; i < astronautRequirement; i++){
            if(hasAstronauts){
                System.out.println("removing crew members");
                hasAstronauts = target.getBoard().removeCrew();}
            else{break;}
        }

        target.setCredits(target.getCredits() + reward);
        cardboard.decrementPosition(target, getPositionPenalty());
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
