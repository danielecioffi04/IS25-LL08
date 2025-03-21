package it.polimi.galaxytrucker.Model.Tiles;

public class NormalCargoHold extends CargoHold {
    private int n_blueGoods;
    private int n_yellowGoods;

    /**
     * NormalCargoHold's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     * @param n_slots number of slots
     * @param n_greenGoods number of green goods
     * @param n_blueGoods number of blue goods
     * @param n_yellowGoods number of yellow goods
     */
    public NormalCargoHold(int right_side, int left_side, int top_side, int bottom_side,
                           int n_slots, int n_greenGoods, int n_blueGoods, int n_yellowGoods, String image) {
        super(right_side, left_side, top_side, bottom_side, n_slots, n_greenGoods, image);
        this.n_blueGoods = n_blueGoods;
        this.n_yellowGoods = n_yellowGoods;
    }

    public int getN_blueGoods() {
        return n_blueGoods;
    }

    public void setN_blueGoods(int n_blueGoods) {
        this.n_blueGoods = n_blueGoods;
    }

    public int getN_yellowGoods() {
        return n_yellowGoods;
    }

    public void setN_yellowGoods(int n_yellowGoods) {
        this.n_yellowGoods = n_yellowGoods;
    }
}
