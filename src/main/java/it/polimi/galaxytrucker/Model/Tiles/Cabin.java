package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.Color;

public class Cabin extends CentralCabin{
    private int n_yellowAliens;
    private int n_purpleAliens;
    /**
     * Cabin's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     * @param n_humans number of humans
     * @param n_yellowAliens number of yellow aliens
     * @param n_purpleAliens number of purple aliens
     *
     */
    public Cabin(int right_side, int left_side, int top_side, int bottom_side, String type, int n_humans, int slots, int n_yellowAliens,
                 int n_purpleAliens, String image) {
        super(right_side, left_side, top_side, bottom_side, n_humans, slots, Color.WHITE, image);
        this.n_yellowAliens = n_yellowAliens;
        this.n_purpleAliens = n_purpleAliens;
    }

    public int getN_yellowAliens() {
        return n_yellowAliens;
    }

    public void setN_yellowAliens(int n_yellowAliens) {
        this.n_yellowAliens = n_yellowAliens;
    }

    public int getN_purpleAliens() {
        return n_purpleAliens;
    }

    public void setN_purpleAliens(int n_purpleAliens){
        this.n_purpleAliens = n_purpleAliens;
    }
}
