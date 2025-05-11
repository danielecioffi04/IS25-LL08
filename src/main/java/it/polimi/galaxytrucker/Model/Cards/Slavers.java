package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Model.Tiles.Cabin;
import it.polimi.galaxytrucker.Model.Tiles.CentralCabin;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.NoHumanToRemoveException;
import javafx.util.Pair;

import java.util.ArrayList;

public class Slavers extends Card{
    private final int firepowerRequirement;
    private final int astronautPenalty;
    private final int positionPenalty;
    private final int reward;

    public Slavers(CardLevel lvl, Boolean learning, CardType type, String image, int firepowerRequirement, int astronautPenalty, int positionPenalty, int reward) {
        super(learning, type, image, lvl);
        this.firepowerRequirement = firepowerRequirement;
        this.astronautPenalty = astronautPenalty;
        this.positionPenalty = positionPenalty;
        this.reward = reward;
    }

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

    public void applyPenalty(ArrayList<Player> losers){
        for(Player target : losers){
            boolean hasAstronauts = true;
            for (int i = 0; i < astronautPenalty; i++){
                if(hasAstronauts){hasAstronauts = target.getBoard().removeCrew();}
                else{break;}
            }
        }
    }

    public void applyReward(Cardboard cardboard, Player winner){
        winner.setCredits(winner.getCredits() + reward);
        cardboard.decrementPosition(winner, positionPenalty);
    }

    public int getFirepowerRequirement() {
        return firepowerRequirement;
    }

    public int getAstronautPenalty() {
        return astronautPenalty;
    }

    public int getPositionPenalty() {
        return positionPenalty;
    }

    public int getReward() {
        return reward;
    }

    @Override
    public String toString() {
        return "Slavers: " +
                "firepowerRequirement=" + firepowerRequirement +
                ", astronautPenalty=" + astronautPenalty +
                ", positionPenalty=" + positionPenalty +
                ", reward=" + reward +
                super.toString();
    }
}
