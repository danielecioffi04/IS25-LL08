package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Tiles.Tile;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TileDeckTest {
    @Test
    void getRandomTile() {
        TileDeck tileDeck = TileDeck.getInstance();
        Tile tile = tileDeck.getRandomTile();
        assertTrue(tileDeck.getPickableCards().contains(tile));
        assertFalse(tileDeck.getHiddenTiles().contains(tile));
    }

    @Test
    void useTile() {
        TileDeck tileDeck = TileDeck.getInstance();
        Tile tile = tileDeck.getRandomTile();
        tileDeck.useTile(tile);
        assertFalse(tileDeck.getPickableCards().contains(tile));
        assertFalse(tileDeck.getHiddenTiles().contains(tile));
    }

    @Test
    void getPickableCards() {
        TileDeck tileDeck = TileDeck.getInstance();
        Tile tile = tileDeck.getRandomTile();
        Tile tile2 = tileDeck.getRandomTile();
        Tile tile3 = tileDeck.getRandomTile();

        assertAll(() -> {
            tileDeck.getPickableCards();
        });

        assertEquals(7, tileDeck.getPickableCards().size()); //Expected 7 because getRandomTile() has been called 7 times before this test is executed
    }

    @Test
    void getHiddenTiles() {
        TileDeck tileDeck = TileDeck.createInstance();
        Tile tile = tileDeck.getRandomTile();
        Tile tile2 = tileDeck.getRandomTile();
        Tile tile3 = tileDeck.getRandomTile();

        assertAll(() -> {
            tileDeck.getHiddenTiles();
        });

        assertEquals(149, tileDeck.getHiddenTiles().size());
    }
}