package it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses;

import it.polimi.galaxytrucker.Network.Responses.Response;

public class GetCentralTileResponse extends Response {
    private String centralCabinImage;

    public GetCentralTileResponse(String requestID, String centralCabinImage) {
        super(requestID);
        this.centralCabinImage = centralCabinImage;
    }

    public String getCentralCabinImage() {
        return centralCabinImage;
    }
}
