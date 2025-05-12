package it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

import java.io.IOException;

public class ChoosePlanetRequest extends Request {
    private int choice;

    public ChoosePlanetRequest(int choice) {
        super();
        this.choice = choice;
    }

    public int getChoice() {
        return choice;
    }


    @Override
    public Response handle(ClientHandler clientHandler) throws IOException {
        MidGameController midGameController = MidGameController.getInstance();
        return midGameController.choosePlanet(clientHandler, this);
    }
}
