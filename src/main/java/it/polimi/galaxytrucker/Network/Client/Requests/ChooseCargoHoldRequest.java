package it.polimi.galaxytrucker.Network.Client.Requests;

import it.polimi.galaxytrucker.Model.Enums.Color;

public class ChooseCargoHoldRequest {
    private int row;
    private int col;
    private String image;
    private Color color;

    public ChooseCargoHoldRequest(int row, int col, String image, Color color) {
        this.row = row;
        this.col = col;
        this.image = image;
        this.color = color;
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

    public Color getColor() {
        return color;
    }
}
