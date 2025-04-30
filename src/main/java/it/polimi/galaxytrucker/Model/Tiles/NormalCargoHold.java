package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.IncompatibleCargoHoldElementException;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.InvalidGoodsToRemoveException;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;

import java.util.HashMap;

public class NormalCargoHold extends CargoHold {

    /**
     * NormalCargoHold's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     * @param n_slots number of slots
     */
    public NormalCargoHold(Connector right_side, Connector left_side, Connector top_side, Connector bottom_side,
                           int n_slots, String image) {
        super(right_side, left_side, top_side, bottom_side, n_slots, image);
    }

    /*
    @Override
    public void addGoods(HashMap<Color, Integer> goods) throws IncompatibleCargoHoldElementException {

        if(goods.containsKey(Color.RED)){
            throw new IncompatibleCargoHoldElementException();
        }

        goods.forEach((color, count) -> {
            if(countGoods() >= getN_slots()){
                System.out.println("Full");
            }
            else{
                if(getGoods().get(color) != null) getGoods().put(color, getGoods().get(color) + 1);
                getGoods().putIfAbsent(color, count);
            }
        });
    }
    */

    /**
     * adds a single box of goods to the ship
     * @param color good to add
     * @throws IncompatibleCargoHoldElementException
     */
    @Override
    public void addGood(Color color) throws IncompatibleCargoHoldElementException {
        if (color == Color.RED){
            throw new IncompatibleCargoHoldElementException();
        }

        if(this.countGoods() >= this.getN_slots()){
            System.out.println("Full");
        }
        else{
            if(getGoods().get(color) != null) getGoods().put(color, getGoods().get(color) + 1);
            getGoods().putIfAbsent(color, 1);
        }
    }

    @Override
    public String toString() {
        return "NormalCargoHold{} " + super.toString();
    }
}
