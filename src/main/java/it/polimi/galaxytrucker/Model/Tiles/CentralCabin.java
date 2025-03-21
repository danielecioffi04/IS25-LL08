package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.Color;

public class CentralCabin extends Tile{
    private final int slots;
    private final Color color;
    private int n_humans;
    /**
     * CentralCabin's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     * @param n_humans number of humans
     * @param color color of the central cabin
     */
    public CentralCabin(int right_side, int left_side, int top_side, int bottom_side, int n_humans, int slots, Color color, String image) {
        super(right_side, left_side, top_side, bottom_side, image);
        this.color = color;
        this.n_humans = n_humans;
        this.slots = slots;
    }

    public int getSlots() {
        return slots;
    }

    public Color getColor() {
        return color;
    }

    public int getN_humans() {
        return n_humans;
    }

    public void setN_humans(int n_humans) {
        this.n_humans = n_humans;
    }
}
