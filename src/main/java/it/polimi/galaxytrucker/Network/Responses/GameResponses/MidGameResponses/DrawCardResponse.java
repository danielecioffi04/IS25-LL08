package it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;

import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Network.Responses.Response;

public class DrawCardResponse extends Response {
    private String image;
    private CardType cardType;

    public DrawCardResponse(String requestID, String image, CardType cardType) {
        super(requestID);
        this.image = image;
        this.cardType = cardType;
    }

    public String getImage() {
        return image;
    }

    public CardType getCardType() {
        return cardType;
    }
}
