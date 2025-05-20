package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Responses.Response;

import java.util.ArrayList;
import java.util.HashMap;

public class GetPositionsResponse extends Response {
    private final HashMap<Color, Integer> positions;
    private final ArrayList<Color> losers;

    public GetPositionsResponse(String requestID, HashMap<Color, Integer> positions, ArrayList<Color> losers) {
        super(requestID);
        this.positions = positions;
        this.losers = losers;
    }

    public ArrayList<Color> getLosers() {
        return losers;
    }

    public HashMap<Color, Integer> getPositions() {
        return positions;
    }
}
