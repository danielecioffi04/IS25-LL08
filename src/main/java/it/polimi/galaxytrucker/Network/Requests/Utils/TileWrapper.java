package it.polimi.galaxytrucker.Network.Requests.Utils;

public class TileWrapper {
    private String image;
    private int rotation;

    public TileWrapper(String image, int rotation) {
        this.image = image;
        this.rotation = rotation;
    }

    public String getImage() {
        return image;
    }

    public int getRotation() {
        return rotation;
    }
}
