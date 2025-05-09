package it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses;

import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Network.Responses.Response;

public class GetMatchTypeResponse extends Response {
    private final MatchType matchType;

    public GetMatchTypeResponse(String requestID, MatchType matchType) {
        super(requestID);
        this.matchType = matchType;
    }

    public MatchType getMatchType() {
        return matchType;
    }
}
