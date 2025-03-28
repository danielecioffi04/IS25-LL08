package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.Color;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TileTest {
    static CentralCabin tile;
    static StructuralModule leftTile;
    static StructuralModule rightTile;
    static StructuralModule topTile;
    static StructuralModule bottomTile;

    @BeforeAll
    static void init() throws Exception {
        leftTile = new StructuralModule(
                new Connector(3, tile),
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                null
        );
        rightTile = new StructuralModule(
                new Connector(3, null),
                new Connector(3, tile),
                new Connector(3, null),
                new Connector(3, null),
                null
        );
        topTile = new StructuralModule(
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, tile),
                null
        );
        bottomTile = new StructuralModule(
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, tile),
                new Connector(3, null),
                null
        );

        tile = new CentralCabin(
                new Connector(3, rightTile),
                new Connector(3, leftTile),
                new Connector(3, topTile),
                new Connector(3, bottomTile),
                2,
                Color.GREEN,
                null
        );
    }

    @Test
    void getRight_side() {
        assertEquals(rightTile, tile.getRight_side().getTile());
    }

    @Test
    void getLeft_side() {
        assertEquals(leftTile, tile.getLeft_side().getTile());
    }

    @Test
    void getTop_side() {
        assertEquals(topTile, tile.getTop_side().getTile());
    }

    @Test
    void getBottom_side() {
        assertEquals(bottomTile, tile.getBottom_side().getTile());
    }

    @Test
    void getRotation() throws Exception {
        tile.setRotation(0);
        assertEquals(0, tile.getRotation());
    }

    @Test
    void setRight_side() throws Exception {
        tile.setRight_side(new Connector(3, leftTile));
        assertEquals(leftTile, tile.getRight_side().getTile());

        tile.setRight_side(new Connector(3, rightTile));
    }

    @Test
    void setRotation() throws Exception {
        tile.setRotation(90);
        assertEquals(90, tile.getRotation());

        assertThrows(Exception.class, ()->{
            tile.setRotation(91);
        });

        assertEquals(rightTile, tile.getTop_side().getTile());
        assertEquals(topTile, tile.getLeft_side().getTile());
        assertEquals(leftTile, tile.getBottom_side().getTile());
        assertEquals(bottomTile, tile.getRight_side().getTile());

        tile.setRotation(270);
        assertEquals(topTile, tile.getTop_side().getTile());
        assertEquals(leftTile, tile.getLeft_side().getTile());
        assertEquals(bottomTile, tile.getBottom_side().getTile());
        assertEquals(rightTile, tile.getRight_side().getTile());

        tile.setRotation(180);
        assertEquals(bottomTile, tile.getTop_side().getTile());
        assertEquals(rightTile, tile.getLeft_side().getTile());
        assertEquals(topTile, tile.getBottom_side().getTile());
        assertEquals(leftTile, tile.getRight_side().getTile());
    }
}