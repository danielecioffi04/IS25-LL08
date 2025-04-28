package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Color;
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
        Player winner = null;
        ArrayList<Player> losers = new ArrayList<>();

        for(Player target : ctx.getCardboard().getOrderedPlayers()){
            if(target.getBoard().countEffectiveFirePower() > firepowerRequirement){
                winner = target;
                break;
            }
            else if (target.getBoard().countEffectiveFirePower() < firepowerRequirement){
                losers.add(target);
            }
        }

        applyPenalty(ctx, losers);
        applyReward(ctx, winner);
    }

    private void applyPenalty(EffectContext ctx, ArrayList<Player> losers){
        for(Player target : losers){
            int count = 2;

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

    private void applyReward(EffectContext ctx, Player winner){
        ArrayList<Pair<CargoHold, Color>> boxes = ctx.getBoxes();

        boolean winnerAccepted = true; //WIP
        if(!winnerAccepted){return;}

        for(Pair<CargoHold, Color> box : boxes){
            CargoHold currentCargoHold = box.getKey();
            Color boxToInsert = box.getValue();
            HashMap<Color, Integer> temp = new HashMap<>();
            temp.put(boxToInsert, 1);

            currentCargoHold.addGoods(temp);
        }

        ctx.getCardboard().decrementPosition(winner, positionPenalty);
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
