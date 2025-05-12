package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Exceptions.TileDeckAlreadyCreatedException;
import it.polimi.galaxytrucker.Model.Tiles.CentralCabin;
import it.polimi.galaxytrucker.Model.Tiles.Tile;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import it.polimi.galaxytrucker.Model.Utils.TileParsers.*;

import java.util.ArrayList;
import java.util.Random;

/**
 * Class that contains all the data structures to create the tiles to be used in game
 */
public class TileDeck {
    private static TileDeck instance;
    private ArrayList<Tile> visibleTiles;
    private ArrayList<Tile> hiddenTiles;
    private ArrayList<Tile> centralCabins;
    private Random randomGenerator = new Random();

    private TileDeck() throws JSONParsingException {
        visibleTiles = new ArrayList<>();
        hiddenTiles = new ArrayList<>();
        centralCabins = new ArrayList<>();

        hiddenTiles.addAll(BatteryJSONParser.parse());
        hiddenTiles.addAll(CabinJSONParser.parse());
        hiddenTiles.addAll(CannonJSONParser.parse());
        hiddenTiles.addAll(CargoHoldJSONParser.parse());
        hiddenTiles.addAll(EngineJSONParser.parse());
        hiddenTiles.addAll(LifeSupportJSONParser.parse());
        hiddenTiles.addAll(ShieldJSONParser.parse());
        hiddenTiles.addAll(StructuralModuleJSONParser.parse());

        centralCabins.add(new CentralCabin(
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                Color.GREEN,
                "/Images/Tiles/GT-new_tiles_16_for web34"
        ));
        centralCabins.add(new CentralCabin(
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                Color.BLUE,
                "/Images/Tiles/GT-new_tiles_16_for web33"
        ));
        centralCabins.add(new CentralCabin(
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                Color.RED,
                "/Images/Tiles/GT-new_tiles_16_for web52"
        ));
        centralCabins.add(new CentralCabin(
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                Color.YELLOW,
                "/Images/Tiles/GT-new_tiles_16_for web61"
        ));
    }

    public static TileDeck createInstance(){
        if(instance == null) instance = new TileDeck();
        else throw new TileDeckAlreadyCreatedException();
        return instance;
    }

    public static TileDeck getInstance(){
        return instance;
    }

    /**
     * Returns a random tile, this method is used when the player takes a tile from the deck.
     * Since the tile has been picked it also need to be set to visible=true and moved to the right arrayList
     * @return random tile to be returned
     */
    public Tile getRandomTile(){
        int randomIndex = randomGenerator.nextInt(hiddenTiles.size());
        Tile result = hiddenTiles.get(randomIndex);
        result.setVisible(true);
        result.setPickable(false);

        visibleTiles.add(result);
        hiddenTiles.remove(result);

        return result;
    }

    /**
     * Returns tile having String tileImage as image path
     * @param tileImage
     * @return
     */
    public Tile getTile(String tileImage){
        Tile res = null;
        for(Tile t : hiddenTiles){
            if(t.getImage().equals(tileImage)) res = t;
        }
        if(res == null){
            for(Tile t : visibleTiles){
                if(t.getImage().equals(tileImage)) res = t;
            }
        }
        if(res == null){
            for(Tile t : centralCabins){
                if(t.getImage().equals(tileImage)) res = t;
            }
        }
        res.setPickable(false);

        return res;
    }

    public void setNotPickable(Tile t){
        t.setPickable(false);
    }

    public void discardTile(Tile t){
        t.setPickable(true);
    }

    /**
     * called when a tile is used in a Ship.
     * When tile is used in a ship the tile needs to be removed from the visible (or hidden) tiles arrayList since it cannot be
     * reused by other players
     */
    public void useTile(Tile tile){
        if(tile.isVisible()) visibleTiles.remove(tile);
        else hiddenTiles.remove(tile);
    }

    /**
     * Returns visible and pickable Tiles
     * @return
     */
    public ArrayList<Tile> getPickableTiles() {
        ArrayList<Tile> result = new ArrayList<>();

        for(Tile t : visibleTiles){
            if(t.isPickable()) result.add(t);
        }

        return result;
    }

    /**
     * Returns hidden tiles
     * @return
     */
    public ArrayList<Tile> getHiddenTiles() {
        return hiddenTiles;
    }
}
