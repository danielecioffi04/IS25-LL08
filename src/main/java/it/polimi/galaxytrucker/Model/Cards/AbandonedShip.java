package it.polimi.galaxytrucker.Model.Cards;
import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidEffectContextException;
import it.polimi.galaxytrucker.Model.Game.Exceptions.RequirementNotMetException;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Model.Tiles.Cabin;
import it.polimi.galaxytrucker.Model.Tiles.CentralCabin;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.NoHumanToRemoveException;
import javafx.util.Pair;

import java.util.ArrayList;
import java.util.HashMap;

public class AbandonedShip extends Card{
    private final int astronautRequirement;
    private final int reward;
    private final int positionPenalty;

    public AbandonedShip(CardLevel lvl, Boolean learning, String image, CardType cardType, int astronautRequirement, int reward, int positionPenalty) {
        super(learning, cardType, image, lvl);
        this.astronautRequirement = astronautRequirement;
        this.reward = reward;
        this.positionPenalty = positionPenalty;
    }

    public int getAstronautRequirement() {
        return astronautRequirement;
    }

    public int getReward() {
        return reward;
    }

    public int getPositionPenalty() {
        return positionPenalty;
    }

    @Override
    public void effect(EffectContext ctx) {
        Player target = ctx.getTarget();
        ArrayList<Pair<CentralCabin, Integer>> cabins = ctx.getCabins();
        Cardboard cardboard = ctx.getCardboard();

        if(target == null || cabins == null || cardboard == null) throw new InvalidEffectContextException();

        for(Pair<CentralCabin, Integer> pair : cabins){
            CentralCabin currentCabin = pair.getKey();
            int nCrewToRemove = pair.getValue();

            for(int i=0 ; i<nCrewToRemove ; i++){
                try {
                    currentCabin.decrementHumans();
                } catch (NoHumanToRemoveException e) {
                    Cabin cabin = ((Cabin) currentCabin);
                    if(cabin.isYellowAlien()) cabin.removeYellowAlien();
                    else if(cabin.isPurpleAlien()) cabin.removePurpleAlien();
                    break;
                }
            }
        }

        cardboard.decrementPosition(target.getUsername(), getPositionPenalty());
    }

    @Override
    public String toString() {
        return "AbandonedShip: " +
                "astronautRequirement=" + astronautRequirement +
                ", reward=" + reward +
                ", positionPenalty=" + positionPenalty +
                super.toString();
    }
}
