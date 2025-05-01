package it.polimi.galaxytrucker.Network.Requests;

import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

import java.io.Serializable;

public abstract class Request implements Serializable {
    public abstract Response handle(ClientHandler clientHandler);
}
