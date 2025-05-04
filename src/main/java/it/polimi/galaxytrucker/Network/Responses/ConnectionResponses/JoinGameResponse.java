package it.polimi.galaxytrucker.Network.Responses.ConnectionResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Responses.Utils.JoinGameResponseCause;

public class JoinGameResponse extends Response {
    private final boolean ok;
    private final boolean canSkipLoading;
    private final JoinGameResponseCause cause;

    public JoinGameResponse(String requestID, boolean ok, boolean canSkipLoading, JoinGameResponseCause cause) {
        super(requestID);
        this.ok = ok;
        this.canSkipLoading = canSkipLoading;
        this.cause = cause;
    }

    public boolean isOk() {
        return ok;
    }

    public JoinGameResponseCause getCause() {
        return cause;
    }

    public boolean isCanSkipLoading() {
        return canSkipLoading;
    }

    @Override
    public String toString() {
        return "JoinGameResponse{" +
                "ok=" + ok +
                ", cause=" + cause +
                "} ";
    }
}
