package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Enums.CannonEngineType;
import it.polimi.galaxytrucker.Model.Enums.Direction;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CannonTest {
    Cannon singleCannon = new Cannon(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            CannonEngineType.SINGLE,
            null
    );

    Cannon doubleCannon = new Cannon(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            CannonEngineType.DOUBLE,
            null
    );

    CannonTest() throws Exception {
    }


    @Test
    void getShootingDirection() {
        assertEquals(Direction.UP, singleCannon.getShootingDirection());
    }

    @Test
    void setShootingDirection() {
        singleCannon.setShootingDirection(Direction.DOWN);
        assertEquals(Direction.DOWN, singleCannon.getShootingDirection());
    }

    @Test
    void getFirepower() {
        assertEquals(1, singleCannon.getFirepower());
        assertEquals(2, doubleCannon.getFirepower());
    }

    @Test
    void setFirepower() {
        singleCannon.setFirepower(3);
        assertEquals(3, singleCannon.getFirepower());
    }

    @Test
    void getType() {
        assertEquals(CannonEngineType.SINGLE, singleCannon.getType());
        assertEquals(CannonEngineType.DOUBLE, doubleCannon.getType());
    }

    @Test
    void getDefaultFirepower() {
        assertEquals(1, singleCannon.getDefaultFirepower());
        assertEquals(2, doubleCannon.getDefaultFirepower());
    }

    @Test
    void setRotation() throws Exception {
        assertThrows(Exception.class, () -> {singleCannon.setRotation(10);});

        singleCannon.setRotation(90);
        assertEquals(0.5, singleCannon.getFirepower());

        singleCannon.setRotation(180);
        assertEquals(0.5, singleCannon.getFirepower());

        singleCannon.setRotation(270);
        assertEquals(0.5, singleCannon.getFirepower());

        singleCannon.setRotation(0);
        assertEquals(1, singleCannon.getFirepower());

        doubleCannon.setRotation(90);
        assertEquals(1, doubleCannon.getFirepower());

        doubleCannon.setRotation(180);
        assertEquals(1, doubleCannon.getFirepower());

        doubleCannon.setRotation(270);
        assertEquals(1, doubleCannon.getFirepower());

        doubleCannon.setRotation(0);
        assertEquals(2, doubleCannon.getFirepower());
    }
}