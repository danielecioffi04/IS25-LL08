package it.polimi.galaxytrucker.Network.Responses;

import java.io.Serializable;

/**
 * Responses sent by the server
 */
public abstract class Response implements Serializable {
    private String requestID;

    public Response(String requestID) {
        this.requestID = requestID;
    }

    public String getRequestID() {
        return requestID;
    }
}
