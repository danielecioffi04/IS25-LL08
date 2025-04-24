package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;
import it.polimi.galaxytrucker.Model.Enums.*;
import it.polimi.galaxytrucker.Model.Cards.Utils.Penalty;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Model.Tiles.Cabin;
import it.polimi.galaxytrucker.Model.Tiles.CargoHold;
import it.polimi.galaxytrucker.Model.Tiles.CentralCabin;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.NoHumanToRemoveException;
import javafx.util.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class CombatZone extends Card{
    private final HashMap<PenaltyRequirement, Penalty> penaltyMap;

    /**
     * Creates a warzone card object.
     * @param penaltyMap Couple PenaltyRequirement - Penalty.
     *                   i.e: PenaltyRequirement = ASTRONAUTS (who has the least amount of astronauts) Penalty = lose 2 astronauts
     */
    public CombatZone(CardLevel lvl, Boolean learning, String image, CardType cardType, HashMap<PenaltyRequirement, Penalty> penaltyMap) {
        super(learning, cardType, image, lvl);
        this.penaltyMap = penaltyMap;
    }

    public HashMap<PenaltyRequirement, Penalty> getPenaltyMap() {
        return penaltyMap;
    }

    public void effect(EffectContext ctx) {
        Cardboard cardboard = ctx.getCardboard();

        for(HashMap.Entry<PenaltyRequirement, Penalty> entry : penaltyMap.entrySet()){
            Player target = findTarget(cardboard, entry.getKey());
            applyPenalty(ctx, entry.getValue(), target);
        }
    }

    private void applyPenalty(EffectContext ctx, Penalty penalty, Player target){
        Cardboard cardboard = ctx.getCardboard();
        ArrayList<Pair<CentralCabin, Integer>> cabins = ctx.getCabins();
        ArrayList<Pair<CargoHold, Color>> boxes = ctx.getBoxes();

        switch (penalty.getEffect()){
            case PenaltyEffect.ASTRONAUTS:
                for(Pair<CentralCabin, Integer> pair : cabins){
                    CentralCabin currentCabin = pair.getKey();
                    int nCrewToRemove = pair.getValue();

                    for(int i=0 ; i<nCrewToRemove ; i++){
                        try {
                            currentCabin.decrementHumans();
                        } catch (NoHumanToRemoveException e) {
                            if(currentCabin instanceof Cabin ){
                                Cabin cabin = ((Cabin) currentCabin);
                                if(cabin.isYellowAlien()) cabin.removeYellowAlien();
                                else if(cabin.isPurpleAlien()) cabin.removePurpleAlien();
                            }
                            else{
                                throw new NoHumanToRemoveException();
                            }
                            //break;
                        }
                    }
                }
                break;

            case PenaltyEffect.BOXES:
                for(Pair<CargoHold, Color> box : boxes){
                    CargoHold currentCargoHold = box.getKey();
                    Color boxToInsert = box.getValue();
                    HashMap<Color, Integer> temp = new HashMap<>();
                    temp.put(boxToInsert, 1);

                    currentCargoHold.removeGoods(temp);
                }
                break;

            case PenaltyEffect.METEORS:
                for(Meteor meteor : penalty.getMeteors()){
                    Random rand = new Random(); //DA CAMBIARE - comunicazione con server per far lanciare dadi
                    target.getBoard().meteorHit(rand.nextInt(11)+2, meteor);
                }
                break;
        }
    }

    private Player findTarget(Cardboard cardboard, PenaltyRequirement penReq){
        Player target = null;
        int min;

        switch (penReq){
            case PenaltyRequirement.ASTRONAUTS:
                target = cardboard.getPlayers().getFirst();
                min = target.getBoard().countShipCrew();
                for(Player p : cardboard.getPlayers()){
                    if(p.getBoard().countShipCrew() < min){
                        target = p;
                        min = target.getBoard().countShipCrew();
                    }
                }
                break;

            case PenaltyRequirement.ENGINE_POWER:
                target = cardboard.getPlayers().getFirst();
                min = target.getBoard().countEffectiveEnginePower();

                for(Player p : cardboard.getPlayers()){
                    if(p.getBoard().countEffectiveEnginePower() < min){
                        target = p;
                        min = target.getBoard().countEffectiveEnginePower();
                    }
                }
                break;

            case PenaltyRequirement.FIREPOWER:
                target = cardboard.getPlayers().getFirst();
                double minFP = target.getBoard().countEffectiveFirePower();
                for(Player p : cardboard.getPlayers()){
                    if(p.getBoard().countEffectiveFirePower() < minFP){
                        target = p;
                        minFP = target.getBoard().countEffectiveFirePower();
                    }
                }
                break;
        }

        return target;
    }

    @Override
    public String toString() {
        return "CombatZone: " +
                "penaltyMap=" + penaltyMap +
                super.toString();
    }
}
