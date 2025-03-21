package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.Direction;

public abstract class Engine extends Tile{
    private Direction direction;
    private int power;
    /**
     * Engine's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     * @param direction engine's direction (single or double)
     * @param power power
     */
    public Engine(int right_side, int left_side, int top_side, int bottom_side, Direction direction, int power, String image) {
        super(right_side, left_side, top_side, bottom_side, image);
        this.direction = direction;
        this.power = power;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    /**
     * override of setRotation in the Tile class, it sets the direction
     * @param rotation it's the angle of rotation
     */
    @Override
    public void setRotation(int rotation) {
        super.setRotation(rotation);
        if(this.getRotation() == 90){
            this.direction = Direction.LEFT;
        }
        else if(this.getRotation() == 180){
            this.direction = Direction.DOWN;
        }
        else if(this.getRotation() == 270){
            this.direction = Direction.RIGHT;
        }
    }
}
