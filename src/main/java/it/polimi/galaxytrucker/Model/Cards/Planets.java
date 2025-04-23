package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.ArrayList;
import java.util.HashMap;

public class Planets extends Card{
    private final ArrayList<HashMap<Color, Integer>> boxes;
    private final int positionPenalty;

    public Planets(CardLevel lvl, Boolean learning, CardType type, String image, ArrayList<HashMap<Color, Integer>> boxes, int positionPenalty) {
        super(learning, type, image, lvl);
        this.boxes = boxes;
        this.positionPenalty = positionPenalty;
    }

    @Override
    public void effect(EffectContext ctx) {

    }

    public ArrayList<HashMap<Color, Integer>> getBoxes() {
        return boxes;
    }

    public int getPositionPenalty() {
        return positionPenalty;
    }

    @Override
    public String toString() {
        return "Planets: " +
                "boxes=" + boxes +
                ", positionPenalty=" + positionPenalty +
                super.toString();
    }
}
