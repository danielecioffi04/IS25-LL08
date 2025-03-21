package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.Direction;

public class DoubleEngine extends Engine {

    /**
     * DoubleEngine's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     */
    public DoubleEngine(int right_side, int left_side, int top_side, int bottom_side, String image) {
        super(right_side, left_side, top_side, bottom_side, Direction.DOWN, 2, image);
    }

    /**
     * WIP: tells if a double engine is usable
     * @return true if there's enough batteries
     */
    public boolean isUsable(){
        return true;
    }
}
