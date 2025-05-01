package it.polimi.galaxytrucker.Network.Requests.GameRequests;

import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

import java.util.ArrayList;

public class ViewCardsRequest extends Request {
    private ArrayList<String> images;

    public ViewCardsRequest(ArrayList<String> images) {
        super();
        this.images = images;
    }

    public ArrayList<String> getImages() {
        return images;
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        return null;
    }
}
