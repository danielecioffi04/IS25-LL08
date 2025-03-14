package it.polimi.galaxytrucker.Model.Tiles;

public class LifeSupportSystem extends Tile{
    private String color;
    /**
     * Tile constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     */
    public LifeSupportSystem(int right_side, int left_side, int top_side, int bottom_side, String color) {
        super(right_side, left_side, top_side, bottom_side);
        this.color = color;
    }

    public String getColor() {
        return this.color;
    }
}
