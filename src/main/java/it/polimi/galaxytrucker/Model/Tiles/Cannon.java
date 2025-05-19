package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Enums.CannonEngineType;
import it.polimi.galaxytrucker.Model.Enums.Direction;
import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidRotationException;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;

/**
 * Cannon class, it can be single or double
 */
public class Cannon extends Tile{
    private final CannonEngineType type;
    private Direction shootingDirection = Direction.UP;
    private final int defaultFirepower;
    private double firepower;
    private boolean active;

    /**
     * Cannon's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     */
    public Cannon(Connector right_side, Connector left_side, Connector top_side, Connector bottom_side,
                  CannonEngineType type, String image) {
        super(right_side, left_side, top_side, bottom_side, image);
        this.type = type;
        if(type == CannonEngineType.DOUBLE) this.defaultFirepower = 2;
        else this.defaultFirepower = 1;
        this.firepower = defaultFirepower;
    }

    public Direction getShootingDirection() {
        return shootingDirection;
    }

    public void setShootingDirection(Direction shootingDirection) {
        this.shootingDirection = shootingDirection;
    }

    public double getFirepower() {
        return firepower;
    }

    public void setFirepower(double firepower) {
        this.firepower = firepower;
    }

    public CannonEngineType getType() {
        return type;
    }

    public int getDefaultFirepower() {
        return defaultFirepower;
    }

    @Override
    public void setRotation(int rotation) throws InvalidRotationException {
        super.setRotation(rotation);

       if(this.getRotation() == 0){
           this.setFirepower(defaultFirepower);
           this.setShootingDirection(Direction.UP);
       }

        if(this.getRotation() == 90){
            this.setFirepower((double) defaultFirepower /2);
            this.setShootingDirection(Direction.LEFT);
        }
        if(this.getRotation() == 180){
            this.setFirepower((double) defaultFirepower /2);
            this.setShootingDirection(Direction.DOWN);
        }
        if(this.getRotation() == 270) {
            this.setFirepower((double) defaultFirepower/2);
            this.setShootingDirection(Direction.RIGHT);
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
        return "Cannon{" +
                "type=" + type +
                ", shootingDirection=" + shootingDirection +
                ", defaultFirepower=" + defaultFirepower +
                ", firepower=" + firepower +
                '}' + super.toString();
    }
}
