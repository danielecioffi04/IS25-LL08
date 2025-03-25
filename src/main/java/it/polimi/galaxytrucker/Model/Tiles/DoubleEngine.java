package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.Direction;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;

public class DoubleEngine extends Engine {

    /**
     * DoubleEngine's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     */
    public DoubleEngine(Connector right_side, Connector left_side, Connector top_side, Connector bottom_side,
                        String image) {
        super(right_side, left_side, top_side, bottom_side, Direction.DOWN, 2, image);
    }
}
