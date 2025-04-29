package it.polimi.galaxytrucker.Network.Client.Requests;

public class ReserveComponentRequest {
    private String image;

    public ReserveComponentRequest(String image) {
        this.image = image;
    }

    public String getImage() {
        return image;
    }
}
