package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Network.Requests.Utils.TileWrapper;
import it.polimi.galaxytrucker.Network.Responses.Response;

import java.util.ArrayList;

public class GetAllBoardsResponse extends Response {
    ArrayList<TileWrapper[][]> boards;
    MatchType matchType;

    public GetAllBoardsResponse(String requestID, ArrayList<TileWrapper[][]> boards, MatchType matchType) {
        super(requestID);
        this.boards = boards;
        this.matchType = matchType;
    }

    public ArrayList<TileWrapper[][]> getBoards() {
        return boards;
    }

    public MatchType getMatchType() {
        return matchType;
    }
}
