package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.List;

/**
 * Represents the Stardust card in the game, which is a specific type of card with its unique behavior.
 * This card is initialized with a specified level, a learning mode indicator, a card type descriptor,
 * and an associated image representation, all of which are passed to the parent Card class.
 */
public class Stardust extends Card{
    public Stardust(CardLevel lvl, Boolean learning, CardType type, String image) {
        super(learning, type, image, lvl);
    }

    /**
     * Applies the Stardust card effect, which adjusts the position of players in the game
     * based on the count of exposed connectors on their boards. The players are processed
     * in reversed order as determined by the game's current state.
     *
     * @param ctx the context in which the effect is applied, containing information about
     *            the game state, players, and other relevant components.
     */
    @Override
    public void effect(EffectContext ctx) {
        Cardboard cardboard = ctx.getCardboard();
        List<Player> reversedPlayers = cardboard.getOrderedPlayers().reversed();

        for(Player target : reversedPlayers){
            cardboard.decrementPosition(target, target.getBoard().countExposedConnectors());
        }
    }

    @Override
    public String toString() {
        return "Stardust: " + super.toString();
    }
}
