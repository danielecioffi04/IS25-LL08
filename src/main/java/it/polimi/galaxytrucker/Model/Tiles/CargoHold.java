package it.polimi.galaxytrucker.Model.Tiles;

public abstract class CargoHold extends Tile{
    private final int n_slots;
    private int n_greenGoods;
    /**
     * CargoHold's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     * @param n_slots number of slots
     * @param n_greenGoods number of green goods
     */
    public CargoHold(int right_side, int left_side, int top_side, int bottom_side, int n_slots, int n_greenGoods, String image) {
        super(right_side, left_side, top_side, bottom_side, image);
        this.n_slots = n_slots;
        this.n_greenGoods = n_greenGoods;
    }

    public int getN_slots() {
        return n_slots;
    }

    public int getN_greenGoods() {
        return n_greenGoods;
    }

    public void setN_greenGoods(int n_greenGoods) {
        this.n_greenGoods = n_greenGoods;
    }
}
