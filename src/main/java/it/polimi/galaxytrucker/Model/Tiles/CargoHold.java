package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.IncompatibleCargoHoldElementException;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.InvalidGoodsToRemoveException;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import javafx.util.Pair;

import java.util.HashMap;

public abstract class CargoHold extends Tile{
    private final int n_slots;
    private HashMap<Color, Integer> goods = new HashMap<>();
    /**
     * CargoHold's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     * @param n_slots number of slots
     */
    public CargoHold(Connector right_side, Connector left_side, Connector top_side, Connector bottom_side,
                     int n_slots, String image) {
        super(right_side, left_side, top_side, bottom_side, image);
        this.n_slots = n_slots;

        for(Color c : Color.values()){
            goods.put(c, 0);
        }
    }

    public int getN_slots() {
        return n_slots;
    }

    public HashMap<Color, Integer> getGoods() {
        return goods;
    }

    //public abstract void addGoods(HashMap<Color, Integer> goods) throws IncompatibleCargoHoldElementException;

    /**
     * adds a single box of goods to the ship
     * @param color good to add
     * @throws IncompatibleCargoHoldElementException
     */
    public void addGood(Color color) throws IncompatibleCargoHoldElementException{
        if(color != Color.GREEN){
            throw new IncompatibleCargoHoldElementException();
        }

        if(this.countGoods() >= this.getN_slots()){
            System.out.println("Full");
        }
        else{
            if(getGoods().get(color) != null) getGoods().put(color, getGoods().get(color) + 1);
            getGoods().putIfAbsent(color, 1);
        }
    };

    public void removeGoods(HashMap<Color, Integer> goods) {
        goods.forEach((color, count) -> {
            if(getGoods().get(color) > count){
                getGoods().put(color, getGoods().get(color) - count);
            }
            else throw new InvalidGoodsToRemoveException();
        });
    }

    public int countGoods(){
        int countTot = 0;
        for(int count : this.goods.values()){
            countTot += count;
        }
        return countTot;
    }

    @Override
    public String toString() {
        return "CargoHold{" +
                "n_slots=" + n_slots +
                ", goods=" + goods +
                "} " + super.toString();
    }
}
