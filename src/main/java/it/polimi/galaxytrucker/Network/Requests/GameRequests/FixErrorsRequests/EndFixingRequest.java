package it.polimi.galaxytrucker.Network.Requests.GameRequests.FixErrorsRequests;

import it.polimi.galaxytrucker.Controller.FixErrorsController;
import it.polimi.galaxytrucker.Controller.ShipBuildingController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class EndFixingRequest extends Request {
    public EndFixingRequest() {
        super();
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        FixErrorsController fixErrorsController = FixErrorsController.getInstance();
        return fixErrorsController.endFixing(clientHandler, this);
    }
}
