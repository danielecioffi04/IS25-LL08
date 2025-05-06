package it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests;

import it.polimi.galaxytrucker.Controller.ShipBuildingController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

import java.io.IOException;

public class ChooseDiscardedTileRequest extends Request {
    private final String image;

    public ChooseDiscardedTileRequest(String image) {
        super();
        this.image = image;
    }

    @Override
    public Response handle(ClientHandler clientHandler) throws IOException {
        ShipBuildingController shipBuildingController = ShipBuildingController.getInstance();
        return shipBuildingController.chooseDiscardedTile(this);
    }

    public String getImage() {
        return image;
    }
}
