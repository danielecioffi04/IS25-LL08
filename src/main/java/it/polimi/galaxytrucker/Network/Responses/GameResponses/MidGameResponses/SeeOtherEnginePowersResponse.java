package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class SeeOtherEnginePowersResponse extends Response {
    int[] enginePowers;

    public SeeOtherEnginePowersResponse(String requestID, int[] enginePowers) {
        super(requestID);
        this.enginePowers = enginePowers;
    }

    public int[] getEnginePowers() {
        return enginePowers;
    }
}
