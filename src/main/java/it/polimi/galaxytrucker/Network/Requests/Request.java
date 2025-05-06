package it.polimi.galaxytrucker.Network.Requests;

import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

import java.io.IOException;
import java.io.Serializable;
import java.util.UUID;

/**
 * Requests sent by the client
 */
public abstract class Request implements Serializable {
    public final String requestID;

    protected Request() {
        this.requestID = UUID.randomUUID().toString();
    }

    public String getRequestID() {
        return requestID;
    }

    public abstract Response handle(ClientHandler clientHandler) throws IOException;
}
