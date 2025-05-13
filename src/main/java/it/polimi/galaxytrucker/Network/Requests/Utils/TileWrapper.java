package it.polimi.galaxytrucker.Network.Requests.Utils;

import java.io.Serializable;

public class TileWrapper implements Serializable {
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
