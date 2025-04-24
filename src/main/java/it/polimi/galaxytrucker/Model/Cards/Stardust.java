package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.ArrayList;
import java.util.List;

public class Stardust extends Card{
    public Stardust(CardLevel lvl, Boolean learning, CardType type, String image) {
        super(learning, type, image, lvl);
    }
    
    @Override
    public void effect(EffectContext ctx) {
        Cardboard cardboard = ctx.getCardboard();
        List<Player> reversedPlayers = cardboard.getPlayers().reversed();

        for(Player target : reversedPlayers){
            cardboard.decrementPosition(target.getUsername(), target.getBoard().countExposedConnectors());
        }
    }

    @Override
    public String toString() {
        return "Stardust: " + super.toString();
    }
}
