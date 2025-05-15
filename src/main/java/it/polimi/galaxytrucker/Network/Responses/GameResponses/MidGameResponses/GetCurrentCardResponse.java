package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class GetCurrentCardResponse extends Response {
    private final String image;

    public GetCurrentCardResponse(String requestID, String image) {
        super(requestID);
        this.image = image;
    }

    public String getImage() {
        return image;
    }
}
