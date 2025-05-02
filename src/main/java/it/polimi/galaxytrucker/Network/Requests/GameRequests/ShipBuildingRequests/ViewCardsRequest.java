package it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests;

import it.polimi.galaxytrucker.Controller.ShipBuildingController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

import java.util.ArrayList;

public class ViewCardsRequest extends Request {
    private final int pileNumber;

    public ViewCardsRequest(ArrayList<String> images, int pileNumber) {
        super();
        this.pileNumber = pileNumber;
    }

    public int getPileNumber() {
        return pileNumber;
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        ShipBuildingController shipBuildingController = ShipBuildingController.getInstance();
        return shipBuildingController.viewPile(this);
    }
}
