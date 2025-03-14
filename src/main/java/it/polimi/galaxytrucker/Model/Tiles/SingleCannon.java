package it.polimi.galaxytrucker.Model.Tiles;

public class SingleCannon extends Cannon{

    /**
     * SingleCannon's constructor, shootingDirection and firepower are set by default
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     */
    public SingleCannon(int right_side, int left_side, int top_side, int bottom_side) {
        super(right_side, left_side, top_side, bottom_side, "Top", 1);
    }

    /**
     * override of setRotation in the Tile class, it sets the firepower and the shooting direction
     * @param rotation it's the angle of rotation
     */
    @Override
    public void setRotation(int rotation) {
        super.setRotation(rotation);
        if(this.getRotation() == 90){
            this.setFirepower(0.5);
            this.setShootingDirection("Left");
        }
        if(this.getRotation() == 180){
            this.setFirepower(0.5);
            this.setShootingDirection("Bottom");
        }
        if(this.getRotation() == 270){
            this.setFirepower(0.5);
            this.setShootingDirection("Right");
        }
    }
}
