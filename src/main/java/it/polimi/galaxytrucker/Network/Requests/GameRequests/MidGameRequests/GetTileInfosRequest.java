package it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

import java.io.IOException;

public class GetTileInfosRequest extends Request {
    private final int row;
    private final int col;

    public GetTileInfosRequest(int row, int col) {
        super();
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    @Override
    public Response handle(ClientHandler clientHandler) throws IOException {
        MidGameController midGameController = MidGameController.getInstance();
        return midGameController.getTileInfos(clientHandler,this);
    }
}
