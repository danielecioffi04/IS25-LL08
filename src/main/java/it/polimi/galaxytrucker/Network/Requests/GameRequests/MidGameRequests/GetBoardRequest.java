package it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests;

import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class GetBoardRequest extends Request {
    public GetBoardRequest() {super();}

    @Override
    public Response handle(ClientHandler clientHandler) {
        return null;
    }
}
