package it.polimi.galaxytrucker.Network.Messages.MidGameMessages;

import it.polimi.galaxytrucker.Model.Enums.Direction;
import it.polimi.galaxytrucker.Network.Messages.Message;

public class DiceResultMessage extends Message {
    private final int result;
    private final Direction direction;
    private final boolean big;

    public DiceResultMessage(int result, Direction direction, boolean big) {
        this.result = result;
        this.direction = direction;
        this.big = big;
    }

    public boolean isBig() {
        return big;
    }

    public Direction getDirection() {
        return direction;
    }

    public int getResult() {
        return result;
    }
}
