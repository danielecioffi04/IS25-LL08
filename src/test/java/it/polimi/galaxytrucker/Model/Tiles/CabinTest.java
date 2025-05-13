package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CabinTest {
    Cabin cabin = new Cabin(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            null
    );

    public CabinTest() throws Exception {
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
    void insertYellowAlien() throws Exception {
        cabin.insertYellowAlien();
        assertFalse(cabin.isYellowAlien());
    }

    @Test
    void insertPurpleAlien() throws Exception {
        cabin.insertPurpleAlien();
        assertFalse(cabin.isPurpleAlien());
    }

    @Test
    void removeYellowAlienWhenNoAlien(){
        assertThrows(Exception.class, ()->{
           cabin.removeYellowAlien();
        });
    }

    @Test
    void removePurpleAlienWhenNoAlien(){
        assertThrows(Exception.class, ()->{
            cabin.removeYellowAlien();
        });
    }
}