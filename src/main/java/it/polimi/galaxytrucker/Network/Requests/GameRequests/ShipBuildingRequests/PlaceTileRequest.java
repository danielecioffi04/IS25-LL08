package it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests;

import it.polimi.galaxytrucker.Controller.ShipBuildingController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class PlaceTileRequest extends Request {
    private int row;
    private int col;
    private int rotation;
    private String image;

    public PlaceTileRequest(String image, int rotation, int col, int row) {
        super();
        this.image = image;
        this.rotation = rotation;
        this.col = col;
        this.row = row;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getRotation() {
        return rotation;
    }

    public String getImage() {
        return image;
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        ShipBuildingController shipBuildingController = ShipBuildingController.getInstance();
        return shipBuildingController.PlaceTileRequest(clientHandler,this);
    }
}
