package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Model.Tiles.CargoHold;
import javafx.util.Pair;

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

    /**
     * Effect that applies to only one player
     * Method receives context: target, boxes to add and adds them to the target's board
     * @param ctx
     */
    @Override
    public void effect(EffectContext ctx) {
        Player target = ctx.getTarget();
        Cardboard cardboard = ctx.getCardboard();
        ArrayList<Pair<CargoHold, Color>> boxes = ctx.getBoxes();

        for(Pair<CargoHold, Color> box : boxes){
            CargoHold currentCargoHold = box.getKey();
            Color boxToInsert = box.getValue();
            HashMap<Color, Integer> temp = new HashMap<>();
            temp.put(boxToInsert, 1);

            currentCargoHold.addGoods(temp);
        }

        cardboard.decrementPosition(target.getUsername(), getPositionPenalty());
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
