package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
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

    //WIP
    private void applyPenalty(EffectContext ctx, ArrayList<Player> losers){
        ArrayList<Pair<CentralCabin, Integer>> cabins = ctx.getCabins(); //BISOGNA CAPIRE COME GESTIRE LE CABINE CHE VENGONO SCELTE DAI PLAYER

        //PROBABILE COMUNICAZIONE SERVER/CLIENT

        for(Pair<CentralCabin, Integer> pair : cabins){
            CentralCabin currentCabin = pair.getKey();
            int nCrewToRemove = pair.getValue();

            for(int i=0 ; i<nCrewToRemove ; i++){
                try {
                    currentCabin.decrementHumans();
                } catch (NoHumanToRemoveException e) {
                    if(currentCabin instanceof Cabin){
                        Cabin cabin = ((Cabin) currentCabin);
                        if(cabin.isYellowAlien()) cabin.removeYellowAlien();
                        else if(cabin.isPurpleAlien()) cabin.removePurpleAlien();
                    }
                    else{
                        throw new NoHumanToRemoveException();
                    }
                }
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
