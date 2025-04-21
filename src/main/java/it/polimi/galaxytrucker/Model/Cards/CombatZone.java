package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.PenaltyRequirement;
import it.polimi.galaxytrucker.Model.Cards.Utils.Penalty;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.States.State;

import java.util.HashMap;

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

    public void effect(Model model, State currentState) {
        //WIP
    }

    @Override
    public String toString() {
        return "CombatZone: " +
                "penaltyMap=" + penaltyMap +
                super.toString();
    }
}
