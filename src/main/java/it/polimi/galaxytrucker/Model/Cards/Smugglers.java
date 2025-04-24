package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.ArrayList;
import java.util.HashMap;

public class Smugglers extends Card{
    private final int firepowerRequirement;
    private final int boxPenalty;
    private final int daysPenalty;
    private final HashMap<Color, Integer> reward;

    public Smugglers(CardLevel lvl, Boolean learning, CardType type, String image, int firepowerRequirement, int boxPenalty, int daysPenalty, HashMap<Color, Integer> reward) {
        super(learning, type, image, lvl);
        this.firepowerRequirement = firepowerRequirement;
        this.boxPenalty = boxPenalty;
        this.daysPenalty = daysPenalty;
        this.reward = reward;
    }

    @Override
    public void effect(EffectContext ctx) {
        Player winner = null;
        ArrayList<Player> losers = new ArrayList<>();

        for(Player target : ctx.getCardboard().getPlayers()){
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
        
    }

    private void applyReward(EffectContext ctx, Player winner){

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

    public int getDaysPenalty() {
        return daysPenalty;
    }

    @Override
    public String toString() {
        return "Smugglers: " +
                "firepowerRequirement=" + firepowerRequirement +
                ", boxPenalty=" + boxPenalty +
                ", daysPenalty=" + daysPenalty +
                ", reward=" + reward +
                super.toString();
    }
}
