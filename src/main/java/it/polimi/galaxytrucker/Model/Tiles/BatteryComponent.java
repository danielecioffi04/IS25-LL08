package it.polimi.galaxytrucker.Model.Tiles;

public class BatteryComponent extends Tile{
    private final int slots;
    private int n_batteries;
    /**
     * BatteryComponent's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     */
    public BatteryComponent(int right_side, int left_side, int top_side, int bottom_side, int n_batteries, int slots, String image) {
        super(right_side, left_side, top_side, bottom_side, image);
        this.n_batteries = n_batteries;
        this.slots = slots;
    }

    public int getSlots() {
        return slots;
    }

    public int getN_batteries() {
        return n_batteries;
    }

    public void setN_batteries(int n_batteries) {
        this.n_batteries = n_batteries;
    }
}
