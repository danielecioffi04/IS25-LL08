package it.polimi.galaxytrucker.Model.Cards.Utils;

import it.polimi.galaxytrucker.Model.Enums.Direction;
import it.polimi.galaxytrucker.Model.Enums.MeteorType;

/**
 * Represents a meteor in the game, which can be defined by its direction,
 * type, and size. Meteors serve as a game element that may affect gameplay
 * based on their characteristics.
 */
public class Meteor {
    private final Direction direction;
    private final MeteorType type;
    private final boolean big;

    public Meteor(Direction direction, MeteorType type, boolean big) {
        this.direction = direction;
        this.type = type;
        this.big = big;
    }

    public Direction getDirection() {
        return direction;
    }

    public MeteorType getType() {
        return type;
    }

    public boolean isBig() {
        return big;
    }

    @Override
    public String toString() {
        return "Meteor: " +
                "direction=" + direction +
                ", type=" + type +
                ", big=" + big;
    }
}
