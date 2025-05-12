package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;
import javafx.util.Pair;

import java.util.ArrayList;

public class SeeOtherFirepowersResponse extends Response {
    ArrayList<Pair<String, Double>> firePowers;

    public SeeOtherFirepowersResponse(String requestID, ArrayList<Pair<String, Double>> firePowers) {
        super(requestID);
        this.firePowers = firePowers;
    }

    public ArrayList<Pair<String, Double>> getFirePowers() {
        return firePowers;
    }
}
