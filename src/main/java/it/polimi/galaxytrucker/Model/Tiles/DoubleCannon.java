package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.Direction;

public class DoubleCannon extends Cannon{
    /**
     * DoubleCannon's constructor, shootingDirection and firepower are set by default
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     */
    public DoubleCannon(int right_side, int left_side, int top_side, int bottom_side, String image) {
        super(right_side, left_side, top_side, bottom_side, Direction.UP, 2, image);
    }

    /**
     * overrides setRotation method in Tile class, it sets the firepower and the shooting direction
     * @param rotation it's the angle of rotation
     */
    @Override
    public void setRotation(int rotation) {
        super.setRotation(rotation);
        if(this.getRotation() == 90){
            this.setFirepower(1);
            this.setShootingDirection(Direction.LEFT);
        }
        if(this.getRotation() == 180){
            this.setFirepower(1);
            this.setShootingDirection(Direction.DOWN);
        }
        if(this.getRotation() == 270){
            this.setFirepower(1);
            this.setShootingDirection(Direction.RIGHT);
        }
    }

    /**
     * WIP: tells if a double cannon is usable
     * @return true if there's enough batteries
     */
    public boolean isUsable(){
        return true;
    }
}
