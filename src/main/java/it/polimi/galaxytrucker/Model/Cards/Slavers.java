package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.ArrayList;

/**
 * The Slavers class represents a specialized type of card in the game that imposes penalties
 * and rewards players based on their effective firepower. The card determines winners and
 * losers and applies consequences accordingly.
 */
public class Slavers extends Card{
    private final int firepowerRequirement;
    private final int astronautPenalty;
    private final int positionPenalty;
    private final int reward;

    public Slavers(CardLevel lvl, Boolean learning, CardType type, String image, int firepowerRequirement, int astronautPenalty, int positionPenalty, int reward) {
        super(learning, type, image, lvl);
        this.firepowerRequirement = firepowerRequirement;
        this.astronautPenalty = astronautPenalty;
        this.positionPenalty = positionPenalty;
        this.reward = reward;
    }

    /**
     * Determines the outcome of the effect based on the target player's effective firepower
     * relative to the firepower requirement of the Slavers card. Sets the winner in the
     * provided effect context as follows:
     * - Winner is set to 1 if the target's firepower exceeds the requirement.
     * - Winner is set to 0 if the target's firepower equals the requirement.
     * - Winner is set to -1 if the target's firepower is below the requirement.
     *
     * @param ctx The context of the effect, containing the target player and game-specific data.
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

    /**
     * Applies a penalty to the specified list of losing players by removing a number
     * of crew members from their boards equal to the astronaut penalty value.
     * Each player's board is iterated, and crew members are removed up to the penalty limit
     * or until no more crew members are available.
     *
     * @param losers the list of players who lost and will receive the penalty. Each player
     *               in the list will have crew members removed from their board up to the penalty limit.
     */
    public void applyPenalty(ArrayList<Player> losers){
        for(Player target : losers){
            boolean hasAstronauts = true;
            for (int i = 0; i < astronautPenalty; i++){
                if(hasAstronauts){hasAstronauts = target.getBoard().removeCrew();}
                else{break;}
            }
        }
    }

    /**
     * Applies a reward to the specified player and applies a position penalty to the provided
     * cardboard in the game.
     *
     * @param cardboard The game element representing the cardboard on which the position
     *                  penalty will be applied.
     * @param winner    The player who won and will receive the reward in the form of an
     *                  increase in credits.
     */
    public void applyReward(Cardboard cardboard, Player winner){
        winner.setCredits(winner.getCredits() + reward);
        cardboard.decrementPosition(winner, positionPenalty);
    }

    public int getFirepowerRequirement() {
        return firepowerRequirement;
    }

    public int getAstronautPenalty() {
        return astronautPenalty;
    }

    public int getPositionPenalty() {
        return positionPenalty;
    }

    public int getReward() {
        return reward;
    }

    @Override
    public String toString() {
        return "Slavers: " +
                "firepowerRequirement=" + firepowerRequirement +
                ", astronautPenalty=" + astronautPenalty +
                ", positionPenalty=" + positionPenalty +
                ", reward=" + reward +
                super.toString();
    }
}
