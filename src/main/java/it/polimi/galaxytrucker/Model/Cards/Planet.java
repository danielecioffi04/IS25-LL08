package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Enums.CardLevel;
import it.polimi.galaxytrucker.Enums.CardType;
import it.polimi.galaxytrucker.Enums.Color;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Planet extends Card{
    private final ArrayList<HashMap<Color, Integer>> boxes;
    private final int positionPenalty;

    public Planet(CardLevel lvl, Boolean learning, CardType type, String image, ArrayList<HashMap<Color, Integer>> boxes, int positionPenalty) {
        super(learning, type, image, lvl);
        this.boxes = boxes;
        this.positionPenalty = positionPenalty;
    }

    @Override
    public void effect() {

    }

    public ArrayList<HashMap<Color, Integer>> getBoxes() {
        return boxes;
    }

    public int getPositionPenalty() {
        return positionPenalty;
    }

    @Override
    public String toString() {
        return "Planet{" +
                "boxes=" + boxes +
                ", positionPenalty=" + positionPenalty +
                "} " + super.toString();
    }
}
