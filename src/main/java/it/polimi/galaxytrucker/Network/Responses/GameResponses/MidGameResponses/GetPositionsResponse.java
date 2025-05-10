package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Responses.Response;

import java.util.HashMap;

public class GetPositionsResponse extends Response {
    HashMap<Color, Integer> positions;

    public GetPositionsResponse(String requestID, HashMap<Color, Integer> positions) {
        super(requestID);
        this.positions = positions;
    }

    public HashMap<Color, Integer> getPositions() {
        return positions;
    }
}
