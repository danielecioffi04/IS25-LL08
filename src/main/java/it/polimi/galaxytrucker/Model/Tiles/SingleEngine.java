package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.Direction;

public class SingleEngine extends Engine{

    /**
     * SingleEngine's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     */
    public SingleEngine(int right_side, int left_side, int top_side, int bottom_side, String image) {
        super(right_side, left_side, top_side, bottom_side, Direction.UP, 1, image);
    }
}
