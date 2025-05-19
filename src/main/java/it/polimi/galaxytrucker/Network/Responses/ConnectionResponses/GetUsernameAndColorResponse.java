package it.polimi.galaxytrucker.Network.Responses.ConnectionResponses;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Responses.Response;

public class GetUsernameAndColorResponse extends Response {
    private String username;
    private Color color;

    public GetUsernameAndColorResponse(String requestID, String username, Color color) {
        super(requestID);
        this.username = username;
        this.color = color;
    }

    public String getUsername() {
        return username;
    }

    public Color getColor() {
        return color;
    }
}
