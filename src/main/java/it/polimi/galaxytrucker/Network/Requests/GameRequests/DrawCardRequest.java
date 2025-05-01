package it.polimi.galaxytrucker.Network.Requests.GameRequests;

import it.polimi.galaxytrucker.Model.Cards.Card;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class DrawCardRequest extends Request {
    private Card card;

    public DrawCardRequest(Card card) {
        super();
        this.card = card;
    }

    public Card getCard() {
        return card;
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        return null;
    }
}
