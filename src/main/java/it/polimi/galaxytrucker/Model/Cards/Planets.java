package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * The Planets class is a specialized type of Card that represents planets in the game.
 * Each Planet object defines a set of resource "boxes" that can be acquired by players,
 * applies penalties to players' positions, and keeps track of available planets.
 */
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

    /**
     * Applies a given number of goods of the specified color to a target player's board.
     * This method iterates over the count of goods to be added, and for each iteration,
     * it places a good of the specified color using the target player's board.
     *
     * @param color the color of the goods to be added to the target player's board
     * @param count the number of goods of the specified color to be added
     * @param target the player to whom the goods will be allocated
     */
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
