package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Random;

public class Pirates extends Card{
    private final int firepowerRequirement;
    private final ArrayList<Meteor> meteors;
    private final int reward;
    private final int positionPenalty;

    public Pirates(CardLevel lvl, Boolean learning, CardType type, String image, int firepowerRequirement, ArrayList<Meteor> meteors, int reward, int positionPenalty) {
        super(learning, type, image, lvl);
        this.firepowerRequirement = firepowerRequirement;
        this.meteors = meteors;
        this.reward = reward;
        this.positionPenalty = positionPenalty;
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

        applyPenalty(losers);
        applyReward(ctx, winner);
    }

    private void applyPenalty(ArrayList<Player> losers){
        Random rand  = new Random();
        int dice;

        for(Meteor meteor : meteors) {
            dice = rand.nextInt(11)+2;

            for(Player target : losers){
                target.getBoard().meteorHit(dice, meteor);
            }
        }
    }

    private void applyReward(EffectContext ctx, Player winner){
        if(winner == null) return;

        //WIP --- IL WINNER PUO' DECIDERE SE ACCETTARE IL PREMIO O NO
        boolean winnerAccepted = true; //WIP
        if(winnerAccepted){
            winner.setCredits(winner.getCredits() + reward);
            ctx.getCardboard().decrementPosition(winner.getUsername(), positionPenalty);
        }
    }

    public int getFirepowerRequirement() {
        return firepowerRequirement;
    }

    public ArrayList<Meteor> getMeteors() {
        return meteors;
    }

    public int getReward() {
        return reward;
    }

    public int getPositionPenalty() {
        return positionPenalty;
    }

    @Override
    public String toString() {
        return "Pirates: " +
                "firepowerRequirement=" + firepowerRequirement +
                ", meteors=" + meteors +
                ", reward=" + reward +
                ", positionPenalty=" + positionPenalty +
                super.toString();
    }
}
