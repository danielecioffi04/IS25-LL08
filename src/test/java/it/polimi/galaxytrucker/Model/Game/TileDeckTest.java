package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Tiles.Tile;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TileDeckTest {
    TileDeck tileDeck = new TileDeck();

    TileDeckTest() throws Exception {
    }

    @Test
    void getRandomTile() {
        Tile tile = tileDeck.getRandomTile();
        assertTrue(tileDeck.getVisibleTiles().contains(tile));
        assertFalse(tileDeck.getHiddenTiles().contains(tile));
    }

    @Test
    void removeTile() {
        Tile tile = tileDeck.getRandomTile();
        tileDeck.removeTile(tile);
        assertFalse(tileDeck.getVisibleTiles().contains(tile));
        assertFalse(tileDeck.getHiddenTiles().contains(tile));
    }

    @Test
    void getVisibleTiles() {
        Tile tile = tileDeck.getRandomTile();
        Tile tile2 = tileDeck.getRandomTile();
        Tile tile3 = tileDeck.getRandomTile();

        assertAll(() -> {
            tileDeck.getVisibleTiles();
        });

        assertEquals(3, tileDeck.getVisibleTiles().size());
    }

    @Test
    void getHiddenTiles() {
        Tile tile = tileDeck.getRandomTile();
        Tile tile2 = tileDeck.getRandomTile();
        Tile tile3 = tileDeck.getRandomTile();

        assertAll(() -> {
            tileDeck.getHiddenTiles();
        });

        assertEquals(149, tileDeck.getHiddenTiles().size());
    }
}