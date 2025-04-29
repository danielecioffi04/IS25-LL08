package it.polimi.galaxytrucker.Network.Client.Requests;

public class ChooseAstronautsRequest {
    private int row;
    private int col;
    private String image;

    public ChooseAstronautsRequest(int row, int col, String image) {
        this.row = row;
        this.col = col;
        this.image = image;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public String getImage() {
        return image;
    }
}

