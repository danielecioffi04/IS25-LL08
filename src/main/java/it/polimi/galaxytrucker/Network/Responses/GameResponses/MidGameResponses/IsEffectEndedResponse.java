package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class IsEffectEndedResponse extends Response {
    public final boolean ended;

    public IsEffectEndedResponse(String requestID, boolean ended) {
        super(requestID);
        this.ended = ended;
    }

    public boolean isEnded() {
        return ended;
    }
}
