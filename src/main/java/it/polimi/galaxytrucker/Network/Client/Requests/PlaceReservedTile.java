package it.polimi.galaxytrucker.Network.Client.Requests;

public class PlaceReservedTile {
    private int row;
    private int col;
    private int rotation;
    private String image;

    public PlaceReservedTile(String image, int rotation, int col, int row) {
        this.image = image;
        this.rotation = rotation;
        this.col = col;
        this.row = row;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getRotation() {
        return rotation;
    }

    public String getImage() {
        return image;
    }
}
