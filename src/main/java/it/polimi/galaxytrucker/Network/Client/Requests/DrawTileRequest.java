package it.polimi.galaxytrucker.Network.Client.Requests;

public class DrawTileRequest {
    private String image;

    public DrawTileRequest(String image) {
        this.image = image;
    }

    public String getImage() {
        return image;
    }
}
