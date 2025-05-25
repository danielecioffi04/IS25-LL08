package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Represents the Smugglers card, which extends the base Card class.
 * The Smugglers card imposes certain penalties on the losers and grants rewards
 * to the winner of a card effect application based on firepower comparisons.
 *
 * The card contains specific properties related to firepower requirements, penalties,
 * and rewards. It also implements the card-specific behavior such as applying effects,
 * penalties, and rewards.
 */
public class Smugglers extends Card{
    private final int firepowerRequirement;
    private final int boxPenalty;
    private final int positionPenalty;
    private final HashMap<Color, Integer> reward;

    public Smugglers(CardLevel lvl, Boolean learning, CardType type, String image, int firepowerRequirement, int boxPenalty, int positionPenalty, HashMap<Color, Integer> reward) {
        super(learning, type, image, lvl);
        this.firepowerRequirement = firepowerRequirement;
        this.boxPenalty = boxPenalty;
        this.positionPenalty = positionPenalty;
        this.reward = reward;
    }

    /**
     * Applies the effect of determining the winner based on the target player's effective firepower.
     * Compares the target player's firepower against a predefined firepower requirement and updates
     * the context's winner attribute accordingly.
     *
     * @param ctx the context containing game state and target player information
     *            used to compute and set the result of the effect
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
     * Applies a penalty to a list of players by removing goods and batteries from their boards.
     * The penalty removes goods in the order of their colors: RED, YELLOW, GREEN, and BLUE,
     * until the required penalty is fulfilled. If there are insufficient goods, it removes batteries.
     *
     * @param losers the list of players who will receive the penalty. Each player's board will
     *               have goods removed according to the penalty rules.
     */
    public void applyPenalty(ArrayList<Player> losers){
        for(Player target : losers){
            int count = this.boxPenalty;

            int goodsRemoved = target.getBoard().goodsToRemove(Color.RED, count);
            count -= goodsRemoved;
            if(count == 0){continue;}

            goodsRemoved = target.getBoard().goodsToRemove(Color.YELLOW, count);
            count -= goodsRemoved;
            if(count == 0){continue;}

            goodsRemoved = target.getBoard().goodsToRemove(Color.GREEN, count);
            count -= goodsRemoved;
            if(count == 0){continue;}

            goodsRemoved = target.getBoard().goodsToRemove(Color.BLUE, count);
            count -= goodsRemoved;
            if(count == 0){continue;}

            System.out.println("Removing " + boxPenalty + " batteries");
            target.getBoard().removeBatteries(count);
        }
    }

    /**
     * Applies rewards to the winning player and adjusts the game board state accordingly.
     * Rewards are applied for each predefined color, and the position of the winner is decremented
     * by a specified penalty value on the cardboard game board.
     *
     * @param cardboard the game board where the changes will be applied, including decrementing the winner's position
     * @param winner the player who has won and will receive the appropriate rewards defined by color
     */
    public void applyReward(Cardboard cardboard, Player winner){
        applyForColor(Color.RED, reward.get(Color.RED), winner);
        applyForColor(Color.YELLOW, reward.get(Color.YELLOW), winner);
        applyForColor(Color.GREEN, reward.get(Color.GREEN), winner);
        applyForColor(Color.BLUE, reward.get(Color.BLUE), winner);

        cardboard.decrementPosition(winner, positionPenalty);
    }

    /**
     * Applies a specified number of goods of a specific color to the winner's board.
     * The method adds the goods iteratively until the count reaches zero, placing them
     * in the appropriate cargo hold slots on the board.
     *
     * @param color the color of the goods to be placed on the winner's board
     * @param count the number of goods to be applied to the board
     * @param winner the player who will receive the goods on their board
     */
    public void applyForColor(Color color, int count, Player winner){
        while(count > 0){
            winner.getBoard().placeGoods(color);
            count--;
        }
    }

    public HashMap<Color, Integer> getReward() {
        return reward;
    }

    public int getFirepowerRequirement() {
        return firepowerRequirement;
    }

    public int getBoxPenalty() {
        return boxPenalty;
    }

    public int getPositionPenalty() {
        return positionPenalty;
    }

    @Override
    public String toString() {
        return "Smugglers: " +
                "firepowerRequirement=" + firepowerRequirement +
                ", boxPenalty=" + boxPenalty +
                ", daysPenalty=" + positionPenalty +
                ", reward=" + reward +
                super.toString();
    }
}
