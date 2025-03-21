package it.polimi.galaxytrucker.Model.Tiles;

/**
 * Structural module's class, it's a tile that has many connectors
 */
public class StructuralModule extends Tile{

    /**
     * Structural module's constructor
     *
     * @param right_side right side of the tile
     * @param left_side left side of the tile
     * @param top_side top side of the tile
     * @param bottom_side bottom side of the tile
     */
    public StructuralModule(int right_side, int left_side, int top_side, int bottom_side, String image) {
        super(right_side, left_side, top_side, bottom_side, image);
    }
}
