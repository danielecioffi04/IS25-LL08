package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.HashMap;

/**
 * Represents an abandoned station card in the game.
 * This card provides a specific effect that applies penalties or rewards
 * to a target player based on its properties.
 */
public class AbandonedStation extends Card{
    private final int astronautRequirement;
    private final int positionPenalty;
    private final HashMap<Color, Integer> reward;

    /**
     * @param astronautRequirement number of required astronauts
     * @param reward list of couple BoxColor - Quantity
     */
    public AbandonedStation(CardLevel lvl, Boolean learning, String image, CardType cardType, int astronautRequirement, int positionPenalty, HashMap<Color, Integer> reward) {
        super(learning, cardType, image, lvl);
        this.astronautRequirement = astronautRequirement;
        this.positionPenalty = positionPenalty;
        this.reward = reward;
    }

    public int getPositionPenalty() {
        return positionPenalty;
    }

    public int getAstronautRequirement() {
        return astronautRequirement;
    }

    public HashMap<Color, Integer> getReward() {
        return reward;
    }

    /**
     * Applies the effect of the AbandonedStation card to the targeted player within the game.
     * This effect distributes rewards in the form of goods of different colors to the target player
     * based on the predefined amounts specified in the reward mapping. Additionally, it penalizes
     * the player by decrementing their position on the board by a specified amount.
     *
     * @param ctx the context in which the effect is being applied, containing necessary
     *            game and player information such as the target player and the game board.
     */
    @Override
    public void effect(EffectContext ctx) {
        Player target = ctx.getTarget();

        applyForColor(Color.RED, reward.get(Color.RED), target);
        applyForColor(Color.YELLOW, reward.get(Color.YELLOW), target);
        applyForColor(Color.GREEN, reward.get(Color.GREEN), target);
        applyForColor(Color.BLUE, reward.get(Color.BLUE), target);

        ctx.getCardboard().decrementPosition(target, positionPenalty);
    }

    public void applyForColor(Color color, int count, Player target){
        while(count > 0){
            target.getBoard().placeGoods(color);
            count--;
        }
    }

    @Override
    public String toString() {
        return "AbandonedStation: " +
                "astronautRequirement=" + astronautRequirement +
                ", positionPenalty=" + positionPenalty +
                ", reward=" + reward +
                super.toString();
    }
}
