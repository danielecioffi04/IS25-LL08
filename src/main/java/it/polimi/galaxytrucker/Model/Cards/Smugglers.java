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

public class Smugglers extends Card{
    private final int firepowerRequirement;
    private final int boxPenalty;
    private final int positionPenalty;
    private final HashMap<Color, Integer> reward;

    public Smugglers(CardLevel lvl, Boolean learning, CardType type, String image, int firepowerRequirement, int boxPenalty, int positionPenalty, HashMap<Color, Integer> reward) {
        super(learning, type, image, lvl);
        this.firepowerRequirement = firepowerRequirement;
        this.boxPenalty = boxPenalty;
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
            int count = this.boxPenalty;

            int goodsRemoved = target.getBoard().goodsToRemove(Color.RED, count);
            count -= goodsRemoved;
            if(count == 0){continue;}

            goodsRemoved = target.getBoard().goodsToRemove(Color.YELLOW, count);
            count -= goodsRemoved;
            if(count == 0){continue;}

            goodsRemoved = target.getBoard().goodsToRemove(Color.GREEN, count);
            count -= goodsRemoved;
            if(count == 0){continue;}

            goodsRemoved = target.getBoard().goodsToRemove(Color.BLUE, count);
            count -= goodsRemoved;
            if(count == 0){continue;}

            target.getBoard().removeBatteries(count);
        }
    }

    public void applyReward(Cardboard cardboard, Player winner){
        applyForColor(Color.RED, reward.get(Color.RED), winner);
        applyForColor(Color.YELLOW, reward.get(Color.YELLOW), winner);
        applyForColor(Color.GREEN, reward.get(Color.GREEN), winner);
        applyForColor(Color.BLUE, reward.get(Color.BLUE), winner);

        cardboard.decrementPosition(winner, positionPenalty);
    }

    public void applyForColor(Color color, int count, Player winner){
        while(count > 0){
            winner.getBoard().placeGoods(color);
            count--;
        }
    }

    public HashMap<Color, Integer> getReward() {
        return reward;
    }

    public int getFirepowerRequirement() {
        return firepowerRequirement;
    }

    public int getBoxPenalty() {
        return boxPenalty;
    }

    public int getPositionPenalty() {
        return positionPenalty;
    }

    @Override
    public String toString() {
        return "Smugglers: " +
                "firepowerRequirement=" + firepowerRequirement +
                ", boxPenalty=" + boxPenalty +
                ", daysPenalty=" + positionPenalty +
                ", reward=" + reward +
                super.toString();
    }
}
