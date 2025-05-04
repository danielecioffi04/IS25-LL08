package it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests;

import it.polimi.galaxytrucker.Controller.ShipBuildingController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class StopViewingCardsRequest extends Request {
    private final int pile;

    public StopViewingCardsRequest(int pile) {
        this.pile = pile;
    }

    public int getPile() {
        return pile;
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        ShipBuildingController shipBuildingController = ShipBuildingController.getInstance();
        return shipBuildingController.stopViewingPile(clientHandler, this);
    }
}
