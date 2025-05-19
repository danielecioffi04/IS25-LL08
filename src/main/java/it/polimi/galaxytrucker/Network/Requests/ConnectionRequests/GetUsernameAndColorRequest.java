package it.polimi.galaxytrucker.Network.Requests.ConnectionRequests;

import it.polimi.galaxytrucker.Controller.ConnectionController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

import java.io.IOException;

public class GetUsernameAndColorRequest extends Request {
    @Override
    public Response handle(ClientHandler clientHandler) throws IOException {
        ConnectionController connectionController = ConnectionController.getInstance();
        return connectionController.getUsernameAndColor(clientHandler, this);
    }
}
