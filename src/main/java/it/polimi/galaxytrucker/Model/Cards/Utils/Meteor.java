package it.polimi.galaxytrucker.Model.Cards.Utils;

import it.polimi.galaxytrucker.Enums.Direction;
import it.polimi.galaxytrucker.Enums.MeteorType;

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
        return "Meteor{" +
                "direction=" + direction +
                ", type=" + type +
                ", big=" + big +
                "}\n";
    }
}
