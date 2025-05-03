package it.polimi.galaxytrucker.Network.Responses.ConnectionResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Responses.Utils.JoinGameResponseCause;

public class JoinGameResponse extends Response {
    private final boolean ok;
    private final JoinGameResponseCause cause;

    public JoinGameResponse(String requestID, boolean ok, JoinGameResponseCause cause) {
        super(requestID);
        this.ok = ok;
        this.cause = cause;
    }

    public boolean isOk() {
        return ok;
    }

    public JoinGameResponseCause getCause() {
        return cause;
    }

    @Override
    public String toString() {
        return "JoinGameResponse{" +
                "ok=" + ok +
                ", cause=" + cause +
                "} ";
    }
}
