package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class IsAsteroidPhaseStartedResponse extends Response {
    private final boolean started;

    public IsAsteroidPhaseStartedResponse(String requestID, boolean started) {
        super(requestID);
        this.started = started;
    }

    public boolean isStarted() {
        return started;
    }
}
