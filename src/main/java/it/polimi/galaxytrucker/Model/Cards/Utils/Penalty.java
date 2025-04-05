package it.polimi.galaxytrucker.Model.Cards.Utils;

import it.polimi.galaxytrucker.Enums.Direction;
import it.polimi.galaxytrucker.Enums.PenaltyEffect;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Class that specifies the effect of cards.
 * i.e. "move back by 3 positions, lose 2 astronauts and so on".
 */
public class Penalty {
    private PenaltyEffect effect;
    private int value;
    private ArrayList<Meteor> meteors;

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
     * @param meteors list of couples <Direction, Boolean>. Direction indicates the direction from which the meteor is coming
     *                         Boolean indicates if it's a big meteor or not. (True = big meteor, False = small meteor)
     */
    public Penalty(PenaltyEffect effect, ArrayList<Meteor> meteors) {
        this.effect = effect;
        this.meteors = meteors;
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

    public ArrayList<Meteor> getMeteors() {
        return meteors;
    }

    public void setMeteors(ArrayList<Meteor> meteors) {
        this.meteors = meteors;
    }

    @Override
    public String toString() {
        return "Penalty{" +
                "effect=" + effect +
                ", value=" + value +
                ", meteors=" + meteors +
                "}\n";
    }
}
