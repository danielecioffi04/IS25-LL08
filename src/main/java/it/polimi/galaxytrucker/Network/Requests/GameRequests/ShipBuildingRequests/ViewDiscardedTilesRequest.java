package it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests;

import it.polimi.galaxytrucker.Controller.ShipBuildingController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class ViewDiscardedTilesRequest extends Request {
    @Override
    public Response handle(ClientHandler clientHandler) {
        ShipBuildingController shipBuildingController = ShipBuildingController.getInstance();
        return shipBuildingController.viewDiscardedTiles(this);
    }
}
