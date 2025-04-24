package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;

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
        for(Player p : cardboard.getPlayers()){
            String username = p.getUsername();
            int steps = p.getBoard().countEffectiveEnginePower();
            if(steps == 0){
                cardboard.setLoser(p);
                return;
            }
            cardboard.incrementPosition(username, steps);
        }
    }

    @Override
    public String toString() {
        return "OpenSpace: " + super.toString();
    }
}
