package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CabinTest {
    Cabin cabin;
    Cabin cabin2;
    Cabin cabin3;
    Cabin cabin4;

    public CabinTest() throws Exception {
        constructorTest();
    }

    @Test
    void constructorTest() throws Exception {
        cabin = new Cabin(
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                2,
                false,
                false,
                null
        );

        cabin2 = new Cabin(
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                0,
                true,
                false,
                null
        );

        cabin3 = new Cabin(
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                0,
                false,
                true,
                null
        );

        Exception exception1 = assertThrows(Exception.class, () -> {
            cabin4 = new Cabin(
                    new Connector(3, null),
                    new Connector(3, null),
                    new Connector(3, null),
                    new Connector(3, null),
                    2,
                    false,
                    true,
                    null
            );
        });
    }

    @Test
    void isYellowAlien() {
        assertEquals(false, cabin.isYellowAlien());
    }

    @Test
    void isPurpleAlien() {
        assertEquals(false, cabin.isYellowAlien());
    }

    @Test
    void removeYellowAlien() {
        try {
            cabin2.removeYellowAlien();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        assertEquals(false, cabin2.isYellowAlien());
    }

    @Test
    void removePurpleAlien() {
        try {
            cabin3.removePurpleAlien();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        assertEquals(false, cabin2.isPurpleAlien());
    }

    @Test
    void removeYellowAlienWhenNoAlien(){
        Exception exception = assertThrows(Exception.class, () -> {
            cabin3.removeYellowAlien();
        });
    }

    @Test
    void removePurpleAlienWhenNoAlien(){
        Exception exception = assertThrows(Exception.class, () -> {
            cabin2.removePurpleAlien();
        });
    }
}