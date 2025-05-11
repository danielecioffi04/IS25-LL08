package it.polimi.galaxytrucker.Network.Requests.GameRequests;

import it.polimi.galaxytrucker.Controller.CardControllers.CardControllerRegistry;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class ChooseDoubleEngineRequest extends Request {
    private int row;
    private int col;
    private String image;

    public ChooseDoubleEngineRequest(int row, int col, String image) {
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
        return null;
    }
}
