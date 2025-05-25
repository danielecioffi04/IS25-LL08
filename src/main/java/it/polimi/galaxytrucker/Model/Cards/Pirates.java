package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.ArrayList;

/**
 * Represents a Pirates card, which is a specific type of card in the game.
 * This card introduces gameplay dynamics involving firepower comparison,
 * meteors impact, rewards, and position penalties.
 * It extends the Card class and implements a unique effect that evaluates
 * the player's effective firepower to determine a winning condition.
 */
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

    /**
     * Determines the winner based on the effective firepower of the target player's board.
     * Compares the target's effective firepower to the card's firepower requirement
     * and sets the result in the game context.
     *
     * @param ctx The effect context containing the target player and relevant game data.
     *            If the target's firepower exceeds the requirement, winner is set to 1.
     *            If it is equal to the requirement, winner is set to 0.
     *            Otherwise, winner is set to -1.
     */
    @Override
    public void effect(EffectContext ctx) {
        Player target = ctx.getTarget();
        if(target.getBoard().countEffectiveFirePower() > firepowerRequirement){
            ctx.setWinner(1);
        }
        else if (target.getBoard().countEffectiveFirePower() == firepowerRequirement){
            ctx.setWinner(0);
        }
        else{ctx.setWinner(-1);}
    }

    public void applyReward(Cardboard cardboard, Player winner){
        winner.setCredits(winner.getCredits() + reward);
        cardboard.decrementPosition(winner, positionPenalty);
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
