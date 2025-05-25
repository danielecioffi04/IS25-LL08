package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.ArrayList;
import java.util.Random;

/**
 * Represents a MeteorSwarm card, which is a specific implementation of a Card.
 * The MeteorSwarm card is associated with an effect involving multiple meteors
 * interacting with the current game state, defined by the provided EffectContext.
 */
public class MeteorSwarm extends Card{
    private final ArrayList<Meteor> meteors;

    public MeteorSwarm(CardLevel lvl, Boolean learning, CardType type, String image, ArrayList<Meteor> meteors) {
        super(learning, type, image, lvl);
        this.meteors = meteors;
    }

    /**
     * Applies the effect of the MeteorSwarm card. This involves iterating through
     * a list of meteors and executing an interaction with each player in the game
     * order, using a random dice value to determine the outcome. The specifics of
     * the interaction are commented out in this implementation.
     *
     * @param ctx the context of the effect, which includes access to the game's
     *            state and a list of players in the defined play order.
     */
    @Override
    public void effect(EffectContext ctx) {
        Random rand = new Random();
        int dice;

        for(Meteor meteor : meteors) {
            dice = rand.nextInt(11)+2;

            for(Player target : ctx.getCardboard().getOrderedPlayers()){
                //target.getBoard().meteorHit(dice, meteor);
            }
        }
    }

    public ArrayList<Meteor> getMeteors() {
        return meteors;
    }

    @Override
    public String toString() {
        return "MeteorSwarm: " +
                "meteors=" + meteors +
                super.toString();
    }
}
