package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Enums.CannonEngineType;
import it.polimi.galaxytrucker.Model.Enums.Direction;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;

public class Engine extends Tile{
    private final CannonEngineType type;
    private Direction direction = Direction.UP;
    private final int power;
    private boolean active;
    /**
     * Engine's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     */
    public Engine(Connector right_side, Connector left_side, Connector top_side, Connector bottom_side,
                  CannonEngineType type, String image) {
        super(right_side, left_side, top_side, bottom_side, image);
        this.type = type;
        if(type == CannonEngineType.SINGLE) this.power = 1;
        else this.power = 2;
    }

    public Direction getDirection() {
        return direction;
    }

    public int getPower() {
        return power;
    }

    public CannonEngineType getType() {
        return type;
    }

    /**
     * override of setRotation in the Tile class, it sets the direction
     * @param rotation it's the angle of rotation
     */
    @Override
    public void setRotation(int rotation)  {
        super.setRotation(rotation);

        if(this.getRotation() == 0){
            this.direction = Direction.UP;
        }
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

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Engine{" +
                "type=" + type +
                ", direction=" + direction +
                ", power=" + power +
                "} " + super.toString();
    }
}
