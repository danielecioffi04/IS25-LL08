package it.polimi.galaxytrucker.Model.Cards.Utils;

import it.polimi.galaxytrucker.Enums.Direction;
import it.polimi.galaxytrucker.Enums.PenaltyEffect;

import java.util.HashMap;
import java.util.List;

/**
 * Class that specifies the effect of cards.
 * i.e. "move back by 3 positions, lose 2 astronauts and so on".
 */
public class Penalty {
    private PenaltyEffect effect;
    private int value;
    private List<HashMap<Direction, Boolean>> meteorDirections;

    /**
     * Constructor for all effects except meteors
     * @param effect
     * @param value
     */
    public Penalty(PenaltyEffect effect, int value) {
        this.effect = effect;
        this.value = value;
    }

    /**
     * Constructor for ONLY the meteor penalty
     * @param effect
     * @param meteorDirections list of couples <Direction, Boolean>. Direction indicates the direction from which the meteor is coming
     *                         Boolean indicates if it's a big meteor or not. (True = big meteor, False = small meteor)
     */
    public Penalty(PenaltyEffect effect, List<HashMap<Direction, Boolean>> meteorDirections) {
        this.effect = effect;
        this.meteorDirections = meteorDirections;
    }

    public PenaltyEffect getEffect() {
        return effect;
    }

    public void setEffect(PenaltyEffect effect) {
        this.effect = effect;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public List<HashMap<Direction, Boolean>> getMeteorDirections() {
        return meteorDirections;
    }

    public void setMeteorDirections(List<HashMap<Direction, Boolean>> meteorDirections) {
        this.meteorDirections = meteorDirections;
    }
}
