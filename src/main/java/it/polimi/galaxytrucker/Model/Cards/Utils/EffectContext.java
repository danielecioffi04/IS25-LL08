package it.polimi.galaxytrucker.Model.Cards.Utils;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Model.Tiles.CargoHold;
import it.polimi.galaxytrucker.Model.Tiles.CentralCabin;
import javafx.util.Pair;

import java.util.ArrayList;

/**
 * Represents the context for the application of an effect in the game.
 * This context contains information about the target player, game elements,
 * and the state of specific components needed to apply an effect.
 */
public class EffectContext {
    private Player target;
    private Cardboard cardboard;
    private ArrayList<Pair<CentralCabin, Integer>> cabins;
    private ArrayList<Pair<CargoHold, Color>> boxes;
    private ArrayList<Meteor> meteors;
    private int winner;
    private int planet;

    public EffectContext(Player target, Cardboard cardboard, ArrayList<Pair<CentralCabin, Integer>> cabins, ArrayList<Pair<CargoHold, Color>> boxes, int planet, ArrayList<Meteor> meteors) {
        this.target = target;
        this.cardboard = cardboard;
        this.cabins = cabins;
        this.boxes = boxes;
        this.planet = planet;
        this.winner = 0;
        this.meteors = meteors;
    }

    public EffectContext(){}

    public int getWinner() {
        return winner;
    }

    public void setWinner(int winner) {
        this.winner = winner;
    }

    public Player getTarget() {
        return target;
    }

    public void setTarget(Player target) {
        this.target = target;
    }

    public Cardboard getCardboard() {
        return cardboard;
    }

    public void setCardboard(Cardboard cardboard) {
        this.cardboard = cardboard;
    }

    public ArrayList<Pair<CentralCabin, Integer>> getCabins() {
        return cabins;
    }

    public void setCabins(ArrayList<Pair<CentralCabin, Integer>> cabins) {
        this.cabins = cabins;
    }

    public ArrayList<Pair<CargoHold, Color>> getBoxes() {
        return boxes;
    }

    public void setBoxes(ArrayList<Pair<CargoHold, Color>> boxes) {
        this.boxes = boxes;
    }

    public int getPlanet() {
        return planet;
    }

    public void setPlanet(int planet) {
        this.planet = planet;
    }

    public ArrayList<Meteor> getMeteors() {
        return meteors;
    }

    public void setMeteors(ArrayList<Meteor> meteors) {
        this.meteors = meteors;
    }
}
