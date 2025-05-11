package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class ActivateDoubleCannonResponse extends Response {
    private boolean ok;
    private String message;

    public ActivateDoubleCannonResponse(String requestID, boolean ok, String message) {
        super(requestID);
        this.ok = ok;
        this.message = message;
    }

    public boolean isOk() {
        return ok;
    }

    public String getMessage() {
        return message;
    }
}
