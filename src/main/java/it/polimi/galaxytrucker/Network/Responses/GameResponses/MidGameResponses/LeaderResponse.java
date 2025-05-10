package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class LeaderResponse extends Response {
    private boolean isLeader;

    public LeaderResponse(String requestID, boolean isLeader) {
        super(requestID);
        this.isLeader = isLeader;
    }

    public boolean isLeader() {
        return this.isLeader;
    }
}
