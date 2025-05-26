package it.polimi.galaxytrucker.Network.Responses.GameResponses.EndGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class GetPlayersCreditsResponse extends Response {
    private String[] playerNames;
    private int[] cardPoints;
    private int[] lostComponents;
    private int[] positionPoints;
    private double[] saleOfGoods;
    private int[] bestLookingShipPoints;

    public GetPlayersCreditsResponse(String requestID, String[] playerNames, int[] cardPoints, int[] lostComponents, int[] positionPoints, double[] saleOfGoods, int[] bestLookingShipPoints) {
        super(requestID);
        this.playerNames = playerNames;
        this.cardPoints = cardPoints;
        this.lostComponents = lostComponents;
        this.positionPoints = positionPoints;
        this.saleOfGoods = saleOfGoods;
        this.bestLookingShipPoints = bestLookingShipPoints;
    }

    public String[] getPlayerNames() {
        return playerNames;
    }

    public int[] getCardPoints() {
        return cardPoints;
    }

    public int[] getLostComponents() {
        return lostComponents;
    }

    public int[] getPositionPoints() {
        return positionPoints;
    }

    public double[] getSaleOfGoods() {
        return saleOfGoods;
    }

    public int[] getBestLookingShipPoints() {
        return bestLookingShipPoints;
    }
}
