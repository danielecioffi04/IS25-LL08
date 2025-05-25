package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;
import it.polimi.galaxytrucker.Model.Cards.Utils.Penalty;
import it.polimi.galaxytrucker.Model.Enums.*;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * The CombatZone class represents a specific type of card used in the game.
 * It extends the Card class and introduces additional functionality
 * for applying penalties to players based on specific requirements.
 * This card is typically used to introduce combat-related penalties into the game.
 */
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

    public ArrayList<Meteor> getMeteors(){
        for(Penalty p : penaltyMap.values()){
            if(p.getEffect() == PenaltyEffect.METEORS) return p.getMeteors();
        }
        return null;
    }

    /**
     * Applies the effects defined for the current context within the game. If the
     * number of players in the game is one, the method returns immediately without
     * applying any effects. Otherwise, iterates through the penalty map to find
     * appropriate targets and applies penalties to them if applicable.
     *
     * @param ctx the context for the effect application, containing the state
     *            of the game and necessary components for determining penalties and
     *            their targets
     */
    public void effect(EffectContext ctx) {
        Cardboard cardboard = ctx.getCardboard();
        if(cardboard.getOrderedPlayers().size() == 1) return;

        for(HashMap.Entry<PenaltyRequirement, Penalty> entry : penaltyMap.entrySet()){
            Player target = findTarget(cardboard, entry.getKey());
            if(target != null) applyPenalty(ctx, entry.getValue(), target);
        }
    }

    /**
     * Applies a specific penalty to a target player based on the context of the game.
     * The method processes different penalty effects such as position changes,
     * astronaut deduction, cargo holds adjustments, or meteor impacts, and updates the
     * game state accordingly.
     *
     * @param ctx the game context containing the state and components necessary for applying penalties
     * @param penalty the penalty to be applied, defining the effect and its parameters
     * @param target the player who is the target of the penalty
     */
    private void applyPenalty(EffectContext ctx, Penalty penalty, Player target){
        Cardboard cardboard = ctx.getCardboard();

        switch (penalty.getEffect()){
            case PenaltyEffect.POSITION:
                cardboard.decrementPosition(target, penalty.getValue());
                break;

            case PenaltyEffect.ASTRONAUTS:
                int nCrewToRemove = penalty.getValue();
                boolean hasAstronauts = true;
                for (int i = 0; i < nCrewToRemove; i++){
                    if(hasAstronauts){hasAstronauts = target.getBoard().removeCrew();}
                    else{break;}
                }

                if(target.getBoard().countShipCrew() == 0) ctx.getCardboard().setLoser(target);
                break;

            case PenaltyEffect.BOXES:
                int count = penalty.getValue();

                int goodsRemoved = target.getBoard().goodsToRemove(Color.RED, count);
                count -= goodsRemoved;
                if(count == 0){break;}

                goodsRemoved = target.getBoard().goodsToRemove(Color.YELLOW, count);
                count -= goodsRemoved;
                if(count == 0){break;}

                goodsRemoved = target.getBoard().goodsToRemove(Color.GREEN, count);
                count -= goodsRemoved;
                if(count == 0){break;}

                goodsRemoved = target.getBoard().goodsToRemove(Color.BLUE, count);
                count -= goodsRemoved;
                if(count == 0){break;}

                target.getBoard().removeBatteries(count);
                break;

            case PenaltyEffect.METEORS:
                ctx.setTarget(target);
                ctx.setMeteors(penalty.getMeteors());
                break;
        }
    }

    /**
     * Determines and returns the player who meets the penalty requirements based on the given
     * criteria and ordered list of players from the provided Cardboard instance.
     * The selection is based on specific penalty criteria such as astronauts, engine power,
     * or firepower, resolving ties by checking player positions.
     *
     * @param cardboard the Cardboard instance containing the list of players and their game state
     * @param penReq the penalty requirement that specifies the criteria to evaluate players
     * @return the Player that matches the specified penalty criteria or null if no players are available
     */
    private Player findTarget(Cardboard cardboard, PenaltyRequirement penReq){
        Player target = null;
        int min;

        if(cardboard.getOrderedPlayers().size() == 0) return null;

        switch (penReq){
            case PenaltyRequirement.ASTRONAUTS:
                target = cardboard.getOrderedPlayers().getFirst();
                min = target.getBoard().countShipCrew();
                for(Player p : cardboard.getOrderedPlayers()){
                    if(p.getBoard().countShipCrew() < min || (p.getBoard().countShipCrew() == min) && p.getPosition() < target.getPosition()){
                        target = p;
                        min = target.getBoard().countShipCrew();
                    }
                }
                break;

            case PenaltyRequirement.ENGINE_POWER:
                target = cardboard.getOrderedPlayers().getFirst();
                min = target.getBoard().countEffectiveEnginePower();

                for(Player p : cardboard.getOrderedPlayers()){
                    if(p.getBoard().countEffectiveEnginePower() < min || ((p.getBoard().countEffectiveEnginePower() == min) && p.getPosition() < target.getPosition())){
                        target = p;
                        min = target.getBoard().countEffectiveEnginePower();
                    }
                }
                break;

            case PenaltyRequirement.FIREPOWER:
                target = cardboard.getOrderedPlayers().getFirst();
                double minFP = target.getBoard().countEffectiveFirePower();
                for(Player p : cardboard.getOrderedPlayers()){
                    if(p.getBoard().countEffectiveFirePower() < minFP || (p.getBoard().countEffectiveFirePower() == minFP && p.getPosition() < target.getPosition())){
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
