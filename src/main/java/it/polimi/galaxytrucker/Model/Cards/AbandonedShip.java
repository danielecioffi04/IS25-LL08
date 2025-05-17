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
        Cardboard cardboard = ctx.getCardboard();

        if(target == null || cardboard == null) throw new InvalidEffectContextException();

        boolean hasAstronauts = true;
        for (int i = 0; i < astronautRequirement; i++){
            if(hasAstronauts){
                System.out.println("removing crew members");
                hasAstronauts = target.getBoard().removeCrew();}
            else{break;}
        }

        target.setCredits(target.getCredits() + reward);
        cardboard.decrementPosition(target, getPositionPenalty());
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
