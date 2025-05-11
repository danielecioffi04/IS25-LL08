package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Model.Tiles.CargoHold;
import javafx.util.Pair;

import java.util.ArrayList;
import java.util.HashMap;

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
     * Effect that applies to only one player (target)
     * Method receives context: target, cardboard, boxes to add and adds them to the ship
     * @param ctx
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
