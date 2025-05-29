package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class IsAsteroidPhaseEndedResponse extends Response {
    private final boolean ended;

    public IsAsteroidPhaseEndedResponse(String requestID, boolean ended) {
        super(requestID);
        this.ended = ended;
    }

    public boolean isEnded() {
        return ended;
    }
}
