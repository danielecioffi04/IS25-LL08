package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.Color;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;

public class LifeSupportSystem extends Tile{
    private final Color color;
    /**
     * Tile constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     */
    public LifeSupportSystem(Connector right_side, Connector left_side, Connector top_side, Connector bottom_side,
                             Color color, String image) {
        super(right_side, left_side, top_side, bottom_side, image);
        this.color = color;
    }

    public Color getColor() {
        return this.color;
    }
}
