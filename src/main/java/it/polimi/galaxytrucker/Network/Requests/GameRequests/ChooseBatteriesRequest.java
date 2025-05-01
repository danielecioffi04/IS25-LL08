package it.polimi.galaxytrucker.Network.Requests.GameRequests;

import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

//PROBABILE CHE NON SERVA
public class ChooseBatteriesRequest extends Request {
    private int row;
    private int col;
    private String image;

    public ChooseBatteriesRequest(int row, int col, String image) {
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
