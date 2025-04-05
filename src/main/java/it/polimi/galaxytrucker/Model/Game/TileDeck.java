package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Tiles.Tile;
import it.polimi.galaxytrucker.Model.Utils.TileParsers.*;

import java.util.ArrayList;

public class TileDeck {
    private ArrayList<Tile> tiles;

    public TileDeck() throws Exception {
        tiles.addAll(BatteryJSONParser.parse());
        tiles.addAll(CabinJSONParser.parse());
        tiles.addAll(CannonJSONParser.parse());
        tiles.addAll(CargoHoldJSONParser.parse());
        tiles.addAll(EngineJSONParser.parse());
        tiles.addAll(LifeSupportJSONParser.parse());
        tiles.addAll(ShieldJSONParser.parse());
        tiles.addAll(StructuralModuleJSONParser.parse());
    }

    public ArrayList<Tile> getTiles() {
        return tiles;
    }

    public void setTiles(ArrayList<Tile> tiles) {
        this.tiles = tiles;
    }
}
