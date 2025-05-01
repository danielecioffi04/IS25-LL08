package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.AlienAlreadyInCabinException;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.NoAlienException;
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
     *
     */
    public Cabin(Connector right_side, Connector left_side, Connector top_side, Connector bottom_side, String image) {
        super(right_side, left_side, top_side, bottom_side, Color.WHITE, image);
        this.yellowAlien = false;
        this.purpleAlien = false;
    }

    public boolean isYellowAlien() {
        return yellowAlien;
    }

    public boolean isPurpleAlien() {
        return purpleAlien;
    }

    public void insertYellowAlien() throws AlienAlreadyInCabinException {
        if(this.yellowAlien) throw new AlienAlreadyInCabinException();

        if(this.getLeft_side().getTile() instanceof LifeSupportSystem && ((LifeSupportSystem)this.getLeft_side().getTile()).getColor() == Color.YELLOW) {
            this.yellowAlien = true;
            return;
        }
        if(this.getRight_side().getTile() instanceof LifeSupportSystem && ((LifeSupportSystem)this.getRight_side().getTile()).getColor() == Color.YELLOW) {
            this.yellowAlien = true;
            return;
        }
        if(this.getTop_side().getTile() instanceof LifeSupportSystem && ((LifeSupportSystem)this.getTop_side().getTile()).getColor() == Color.YELLOW) {
            this.yellowAlien = true;
            return;
        }
        if(this.getBottom_side().getTile() instanceof LifeSupportSystem && ((LifeSupportSystem)this.getBottom_side().getTile()).getColor() == Color.YELLOW) {
            this.yellowAlien = true;
        }
    }

    public void insertPurpleAlien() throws AlienAlreadyInCabinException {
        if(this.purpleAlien) throw new AlienAlreadyInCabinException();

        if(this.getLeft_side().getTile() instanceof LifeSupportSystem && ((LifeSupportSystem)this.getLeft_side().getTile()).getColor() == Color.PURPLE) {
            this.purpleAlien = true;
            return;
        }
        if(this.getRight_side().getTile() instanceof LifeSupportSystem && ((LifeSupportSystem)this.getRight_side().getTile()).getColor() == Color.PURPLE) {
            this.purpleAlien = true;
            return;
        }
        if(this.getTop_side().getTile() instanceof LifeSupportSystem && ((LifeSupportSystem)this.getTop_side().getTile()).getColor() == Color.PURPLE) {
            this.purpleAlien = true;
            return;
        }
        if(this.getBottom_side().getTile() instanceof LifeSupportSystem && ((LifeSupportSystem)this.getBottom_side().getTile()).getColor() == Color.PURPLE) {
            this.purpleAlien = true;
        }
    }

    public void removeYellowAlien() throws NoAlienException {
        if (this.yellowAlien) {
            this.yellowAlien = false;
        } else {
            throw new NoAlienException();
        }
    }

    public void removePurpleAlien() throws NoAlienException {
        if(this.purpleAlien){
            this.purpleAlien = false;
        }
        else{
            throw new NoAlienException();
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
