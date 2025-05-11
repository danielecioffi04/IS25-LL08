package it.polimi.galaxytrucker.Network.Messages.MidGameMessages;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Messages.Message;

import java.util.HashMap;

public class UpdatePositionsMessage extends Message {
    HashMap<Color, Integer> positions;

    public UpdatePositionsMessage(HashMap<Color, Integer> positions) {
        super();
        this.positions = positions;
    }
}
