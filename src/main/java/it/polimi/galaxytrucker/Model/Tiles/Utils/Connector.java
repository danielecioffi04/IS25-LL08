package it.polimi.galaxytrucker.Model.Tiles.Utils;

import it.polimi.galaxytrucker.Model.Tiles.Tile;

public class Connector {
    private final int number;
    private Tile tile;

    public Connector(int number, Tile tile) throws Exception {
        this.number = number;
        this.tile = tile;

        if(number < 0 || number > 3) throw new Exception("Invalid connector type");
    }

    public Tile getTile() {
        return tile;
    }

    public void setTile(Tile tile) throws Exception {
        if(this.tile == null || tile == null){
            this.tile = tile;
        }
        else{
            throw new Exception("Can't change");
        }
    }

    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return "{" +
                "number=" + number +
                ", tile=" + tile +
                '}';
    }
}
