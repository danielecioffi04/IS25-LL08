package it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.ApplyEffectResponse;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;

public class ApplyEffectRequest extends Request {
    private String image;

    public ApplyEffectRequest(String image) {
        super();
        this.image = image;
    }

    @Override
    public Response handle(ClientHandler clientHandler) throws IOException {
        MidGameController midGameController = MidGameController.getInstance();
        ApplyEffectResponse response = (ApplyEffectResponse) midGameController.applyEffect(clientHandler, this);
        midGameController.updatePositions();
        return response;
    }

    public String getImage() {
        return image;
    }
}
