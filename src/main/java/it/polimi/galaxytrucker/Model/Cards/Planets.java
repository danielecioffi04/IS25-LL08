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
    private ArrayList<Integer> availablePlanets;

    public Planets(CardLevel lvl, Boolean learning, CardType type, String image, ArrayList<HashMap<Color, Integer>> boxes, int positionPenalty) {
        super(learning, type, image, lvl);
        this.boxes = boxes;
        this.positionPenalty = positionPenalty;
        this.availablePlanets = new ArrayList<>();
        for(int i = 0; i < boxes.size(); i++) {
            this.availablePlanets.add(i);
        }
    }

    /**
     * Effect that applies to only one player
     * Method receives context: target, boxes to add and adds them to the target's board
     * @param ctx
     */
    @Override
    public void effect(EffectContext ctx) {
        Player target = ctx.getTarget();
        int planet = ctx.getPlanet();

        HashMap<Color, Integer> goods = boxes.get(planet);

        applyForColor(Color.RED, goods.get(Color.RED), target);
        applyForColor(Color.YELLOW, goods.get(Color.YELLOW), target);
        applyForColor(Color.GREEN, goods.get(Color.GREEN), target);
        applyForColor(Color.BLUE, goods.get(Color.BLUE), target);

        availablePlanets.remove((Integer) planet);
        ctx.getCardboard().decrementPosition(target, positionPenalty);
    }

    public void applyForColor(Color color, int count, Player target){
        while(count > 0){
            target.getBoard().placeGoods(color);
            count--;
        }
    }

    public ArrayList<HashMap<Color, Integer>> getBoxes() {
        return boxes;
    }

    public int getPositionPenalty() {
        return positionPenalty;
    }

    public ArrayList<Integer> getAvailablePlanets() {
        return availablePlanets;
    }

    @Override
    public String toString() {
        return "Planets: " +
                "boxes=" + boxes +
                ", positionPenalty=" + positionPenalty +
                super.toString();
    }

}
