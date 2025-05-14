package it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

import java.io.IOException;

public class GetTileInfosRequest extends Request {
    private final String image;

    public GetTileInfosRequest(String image) {
        super();
        this.image = image;
    }

    public String getImage() {
        return image;
    }

    @Override
    public Response handle(ClientHandler clientHandler) throws IOException {
        MidGameController midGameController = MidGameController.getInstance();
        return midGameController.getTileInfos(this);
    }
}
