package it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests;

import it.polimi.galaxytrucker.Controller.ShipBuildingController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class ReserveComponentRequest extends Request {
    private String image;

    public ReserveComponentRequest(String image) {
        super();
        this.image = image;
    }

    public String getImage() {
        return image;
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        ShipBuildingController shipBuildingController = ShipBuildingController.getInstance();
        return shipBuildingController.reserveComponent(clientHandler, this);
    }
}
