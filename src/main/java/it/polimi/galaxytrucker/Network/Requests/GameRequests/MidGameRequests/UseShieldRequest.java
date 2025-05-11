package it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class UseShieldRequest extends Request {
    private final boolean use;

    public UseShieldRequest(boolean use) {
        super();
        this.use = use;
    }

    public boolean isUse() {
        return use;
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        MidGameController midGameController = MidGameController.getInstance();
        return midGameController.useShield(clientHandler, this);
    }
}
