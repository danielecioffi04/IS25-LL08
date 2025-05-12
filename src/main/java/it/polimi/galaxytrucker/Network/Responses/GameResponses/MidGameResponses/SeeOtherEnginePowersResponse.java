package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;
import javafx.util.Pair;

import java.util.ArrayList;

public class SeeOtherEnginePowersResponse extends Response {
    ArrayList<Pair<String, Integer>> enginePowers;

    public SeeOtherEnginePowersResponse(String requestID, ArrayList<Pair<String, Integer>> enginePowers) {
        super(requestID);
        this.enginePowers = enginePowers;
    }

    public ArrayList<Pair<String, Integer>> getEnginePowers() {
        return enginePowers;
    }
}
