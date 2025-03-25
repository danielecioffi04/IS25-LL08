package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.Direction;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;

/**
 * Cannon class, it can be single or double
 */
public abstract class Cannon extends Tile{
    private Direction shootingDirection;
    private double firepower;
    /**
     * Cannon's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     * @param shootingDirection cannon's shooting direction
     * @param firepower firepower
     */
    public Cannon(Connector right_side, Connector left_side, Connector top_side, Connector bottom_side,
                  Direction shootingDirection, int firepower, String image) {
        super(right_side, left_side, top_side, bottom_side, image);
        this.shootingDirection = shootingDirection;
        this.firepower = firepower;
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
}
