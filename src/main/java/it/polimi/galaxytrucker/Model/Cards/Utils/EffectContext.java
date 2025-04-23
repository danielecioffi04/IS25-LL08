package it.polimi.galaxytrucker.Model.Cards.Utils;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Model.Tiles.CargoHold;
import it.polimi.galaxytrucker.Model.Tiles.CentralCabin;
import javafx.util.Pair;

import java.util.ArrayList;
import java.util.HashMap;

public class EffectContext {
    private Player target;
    private Cardboard cardboard;
    private ArrayList<Pair<CentralCabin, Integer>> cabins;
    private ArrayList<Pair<CargoHold, Color>> boxes;
    private Model model;

    public EffectContext(Player target, Cardboard cardboard, ArrayList<Pair<CentralCabin, Integer>> cabins, ArrayList<Pair<CargoHold, Color>> boxes, Model model, int diceResult) {
        this.target = target;
        this.cardboard = cardboard;
        this.cabins = cabins;
        this.boxes = boxes;
        this.model = model;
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
}
