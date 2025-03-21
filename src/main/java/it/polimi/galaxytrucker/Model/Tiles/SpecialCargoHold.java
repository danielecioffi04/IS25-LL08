package it.polimi.galaxytrucker.Model.Tiles;

public class SpecialCargoHold extends CargoHold{
    private int n_redGoods;
    /**
     * CargoHold's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     * @param n_slots     number of slots
     * @param n_greenGoods number of green goods
     * @param n_redGoods number of red goods
     */
    public SpecialCargoHold(int right_side, int left_side, int top_side, int bottom_side, int n_slots,
                            int n_greenGoods, int n_redGoods, String image) {
        super(right_side, left_side, top_side, bottom_side, n_slots, n_greenGoods, image);
        this.n_redGoods = n_redGoods;
    }

    public int getN_redGoods() {
        return n_redGoods;
    }

    public void setN_redGoods(int n_redGoods) {
        this.n_redGoods = n_redGoods;
    }
}
