package it.polimi.galaxytrucker.Network.Requests.GameRequests.FixErrorsRequests;

import it.polimi.galaxytrucker.Controller.FixErrorsController;
import it.polimi.galaxytrucker.Controller.ShipBuildingController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class RemoveTileRequest extends Request {
    private int row;
    private int col;

    public RemoveTileRequest(int row, int col) {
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
    public Response handle(ClientHandler clientHandler) {
        FixErrorsController fixErrorsController = FixErrorsController.getInstance();
        return fixErrorsController.removeTile(clientHandler,this);
    }
}
