package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Requests.Utils.TileWrapper;
import it.polimi.galaxytrucker.Network.Responses.Response;

public class GetBoardResponse extends Response {
    private TileWrapper[][] tiles;

    public GetBoardResponse(String requestID, TileWrapper[][] tiles) {
        super(requestID);
        this.tiles = tiles;
    }

    public TileWrapper[][] getTiles() {
        return tiles;
    }
}
