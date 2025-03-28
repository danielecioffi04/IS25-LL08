package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.CannonEngineType;
import it.polimi.galaxytrucker.Enums.Direction;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EngineTest {
    Engine singleEngine = new Engine(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            CannonEngineType.SINGLE,
            null
            );

    Engine doubleEngine = new Engine(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            CannonEngineType.DOUBLE,
            null
    );

    EngineTest() throws Exception {
    }


    @Test
    void getDirection() {
        assertEquals(Direction.UP, singleEngine.getDirection());
        assertEquals(Direction.UP, doubleEngine.getDirection());
    }

    @Test
    void getPower() {
        assertEquals(1, singleEngine.getPower());
        assertEquals(2, doubleEngine.getPower());
    }

    @Test
    void getType() {
        assertEquals(CannonEngineType.SINGLE, singleEngine.getType());
        assertEquals(CannonEngineType.DOUBLE, doubleEngine.getType());
    }
}