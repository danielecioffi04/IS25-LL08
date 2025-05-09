package it.polimi.galaxytrucker.Network.Requests.GameRequests.FixErrorsRequests;

import it.polimi.galaxytrucker.Controller.FixErrorsController;
import it.polimi.galaxytrucker.Controller.ShipBuildingController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

/**
 * Represents a request to remove a tile from the game board. This class is sent by a client
 * to indicate the specific cell (row, column) on the board to be removed.
 *
 * This request is handled on the server side by invoking the {@code removeTile} method
 * of the {@code FixErrorsController} class, which updates the board and adjusts the
 * player's credits accordingly.
 *
 * It extends {@code Request}, inheriting its unique request ID functionality and the
 * ability to be processed by the server.
 *
 * The key attributes include:
 * - {@code row}: The row of the tile to be removed.
 * - {@code col}: The column of the tile to be removed.
 *
 * The {@code handle} method processes the request using the provided {@code ClientHandler}.
 * It interacts with the server-side logic to perform the tile removal operation and returns
 * a {@code Response} containing the results of the operation.
 */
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
