package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.ArrayList;

/**
 * The OpenSpace class represents a specific type of card
 * that impacts all players in the game by applying its effect.
 * It extends the functionality of the Card base class, defining
 * its unique behavior and properties.
 */
public class OpenSpace extends Card{
    public OpenSpace(CardLevel lvl, Boolean learning, CardType type, String image) {
        super(learning, type, image, lvl);
    }

    /**
     * Effect that applies to every player.
     * Every player increments his position by his enginePower
     * @param ctx
     */
    @Override
    public void effect(EffectContext ctx) {
        Cardboard cardboard = ctx.getCardboard();
        System.out.println("Number of players in cardboard: "+cardboard.getOrderedPlayers().size());
        ArrayList<Player> losers = new ArrayList<>();
        for(Player p : cardboard.getOrderedPlayers()){
            int steps = p.getBoard().countEffectiveEnginePower();
            if(steps == 0){
                losers.add(p);
            }
            cardboard.incrementPosition(p, steps);
        }
        for(Player p : losers) cardboard.setLoser(p);
    }

    @Override
    public String toString() {
        return "OpenSpace: " + super.toString();
    }
}
