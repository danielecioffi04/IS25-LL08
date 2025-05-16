package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class GetTileInfosResponse extends Response {
    private final String title;
    private final String body;

    public GetTileInfosResponse(String requestID, String title, String body) {
        super(requestID);
        this.title = title;
        this.body = body;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }
}
