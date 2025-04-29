package it.polimi.galaxytrucker.Network.Client.Requests;

import it.polimi.galaxytrucker.Model.Cards.Card;

public class DrawCardRequest {
    private Card card;

    public DrawCardRequest(Card card) {
        this.card = card;
    }

    public Card getCard() {
        return card;
    }
}
