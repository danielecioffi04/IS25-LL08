package it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class ActivateDoubleEngineRequest extends Request {
    private int row;
    private int col;
    private String image;

    public ActivateDoubleEngineRequest(int row, int col, String image) {
        super();
        this.row = row;
        this.col = col;
        this.image = image;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public String getImage() {
        return image;
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        MidGameController midGameController = MidGameController.getInstance();
        return midGameController.activateEngine(clientHandler, this);
    }
}
