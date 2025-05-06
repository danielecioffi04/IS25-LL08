package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class SeeOtherFirepowersResponse extends Response {
    double[] firepowers;

    public SeeOtherFirepowersResponse(String requestID, double[] firepowers) {
        super(requestID);
        this.firepowers = firepowers;
    }

    public double[] getFirepowers() {
        return firepowers;
    }
}
