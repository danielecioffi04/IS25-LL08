package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Tiles.Exceptions.InvalidBatterySlotsException;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.NoBatteryToRemoveException;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;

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
    public BatteryComponent(Connector right_side, Connector left_side, Connector top_side, Connector bottom_side, int slots, String image) throws InvalidBatterySlotsException {
        super(right_side, left_side, top_side, bottom_side, image);
        this.slots = slots;
        this.n_batteries = slots;

        if(this.slots > 3 || this.slots < 0) throw new InvalidBatterySlotsException();
    }

    public int getSlots() {
        return slots;
    }

    public int getN_batteries() {
        return n_batteries;
    }

    public void decrementBatteries() throws NoBatteryToRemoveException {
        if(this.n_batteries > 0){
            this.n_batteries--;
        }
        else{
            throw new NoBatteryToRemoveException();
        }
    }

    @Override
    public String toString() {
        return "BatteryComponent{" +
                "slots=" + slots +
                ", n_batteries=" + n_batteries +
                "} " + super.toString();
    }
}
