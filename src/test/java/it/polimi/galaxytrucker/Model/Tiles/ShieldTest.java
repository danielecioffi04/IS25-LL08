package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShieldTest {
    Shield shield = new Shield(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            true,
            true,
            false,
            false,
            null
            );

    ShieldTest() throws Exception {
    }

    @Test
    void isRight_protected() {
        assertEquals(true, shield.isRight_protected());
    }

    @Test
    void isLeft_protected() {
        assertEquals(true, shield.isLeft_protected());
    }

    @Test
    void isTop_protected() {
        assertEquals(false, shield.isTop_protected());
    }

    @Test
    void isBottom_protected() {
        assertEquals(false, shield.isBottom_protected());
    }
}