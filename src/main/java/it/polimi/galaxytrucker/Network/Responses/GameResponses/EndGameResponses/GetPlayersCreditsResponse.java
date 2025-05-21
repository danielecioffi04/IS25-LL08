package it.polimi.galaxytrucker.Network.Responses.GameResponses.EndGameResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class GetPlayersCreditsResponse extends Response {
    private String[] playerNames;
    private int[] lostComponents;
    private int[] positionPoints;
    private int[] saleOfGoods;
    private int[] bestLookingShipPoints;

    public GetPlayersCreditsResponse(String requestID, String[] playerNames, int[] lostComponents, int[] positionPoints, int[] saleOfGoods, int[] bestLookingShipPoints) {
        super(requestID);
        this.playerNames = playerNames;
        this.lostComponents = lostComponents;
        this.positionPoints = positionPoints;
        this.saleOfGoods = saleOfGoods;
        this.bestLookingShipPoints = bestLookingShipPoints;
    }

    public String[] getPlayerNames() {
        return playerNames;
    }

    public int[] getLostComponents() {
        return lostComponents;
    }

    public int[] getPositionPoints() {
        return positionPoints;
    }

    public int[] getSaleOfGoods() {
        return saleOfGoods;
    }

    public int[] getBestLookingShipPoints() {
        return bestLookingShipPoints;
    }
}
