package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.Color;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;

public class Cabin extends CentralCabin{
    private boolean yellowAlien;
    private boolean purpleAlien;
    /**
     * Cabin's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     * @param n_humans number of humans
     * @param yellowAlien tells if there's a yellow alien
     * @param purpleAlien tells if there's a purple alien
     *
     */
    public Cabin(Connector right_side, Connector left_side, Connector top_side, Connector bottom_side
            , int n_humans, boolean yellowAlien, boolean purpleAlien, String image) throws Exception {
        super(right_side, left_side, top_side, bottom_side, n_humans, Color.WHITE, image);
        this.yellowAlien = yellowAlien;
        this.purpleAlien = purpleAlien;

        if(n_humans > 0 && (yellowAlien || purpleAlien)) throw new Exception("Can't have astornauts and alien in the same cabin");
    }

    public boolean isYellowAlien() {
        return yellowAlien;
    }

    public boolean isPurpleAlien() {
        return purpleAlien;
    }

    public void removeYellowAlien() throws Exception {
        if (this.yellowAlien) {
            this.yellowAlien = false;
        } else {
            throw new Exception("Can't remove");
        }
    }

    public void removePurpleAlien() throws Exception {
        if(this.purpleAlien){
            this.purpleAlien = false;
        }
        else{
            throw new Exception("Can't remove");
        }
    }

    @Override
    public String toString() {
        return "Cabin{" +
                "yellowAlien=" + yellowAlien +
                ", purpleAlien=" + purpleAlien +
                "} " + super.toString();
    }
}
