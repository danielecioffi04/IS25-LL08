package it.polimi.galaxytrucker.Network.Messages.MidGameMessages;

import it.polimi.galaxytrucker.Network.Messages.Message;

public class DiceResultMessage extends Message {
    private final int result;

    public DiceResultMessage(int result) {
        this.result = result;
    }

    public int getResult() {
        return result;
    }
}
