package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.Color;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;

public class CentralCabin extends Tile{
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
    public CentralCabin(Connector right_side, Connector left_side, Connector top_side, Connector bottom_side,
                        int n_humans, Color color, String image) throws Exception {
        super(right_side, left_side, top_side, bottom_side, image);
        this.color = color;
        this.n_humans = n_humans;

        if(n_humans > 2 || n_humans < 0) throw new Exception("Invalid humans number");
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

    public void decrementHumans() throws Exception {
        if(this.n_humans > 0){
            this.n_humans--;
        }
        else{
            throw new Exception("Can't decrement");
        }
    }

    @Override
    public String toString() {
        return "CentralCabin{" +
                "color=" + color +
                ", n_humans=" + n_humans +
                "} " + super.toString();
    }
}
