package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Enums.Color;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CentralCabinTest {
    CentralCabin cabin = new CentralCabin(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            2,
            Color.GREEN,
            null
            );

    CentralCabinTest() throws Exception {
    }

    @Test
    void constructorTest(){
        Exception exception = assertThrows(Exception.class, () -> {
            CentralCabin cabin2 = new CentralCabin(
                    new Connector(3, null),
                    new Connector(3, null),
                    new Connector(3, null),
                    new Connector(3, null),
                    3,
                    Color.GREEN,
                    null
            );
        });

        Exception exception2 = assertThrows(Exception.class, () -> {
            CentralCabin cabin2 = new CentralCabin(
                    new Connector(3, null),
                    new Connector(3, null),
                    new Connector(3, null),
                    new Connector(3, null),
                    -1,
                    Color.GREEN,
                    null
            );
        });
    }

    @Test
    void getColor() {
        assertEquals(Color.GREEN, cabin.getColor());
    }

    @Test
    void getN_humans() {
        assertEquals(2, cabin.getN_humans());
    }

    @Test
    void setN_humans() {
        cabin.setN_humans(1);
        assertEquals(1, cabin.getN_humans());
    }

    @Test
    void decrementHumans() throws Exception {
        cabin.decrementHumans();
        assertEquals(1, cabin.getN_humans());
    }

    @Test
    void decrementHumansWhenNoHumans() throws Exception {
        CentralCabin cabin = new CentralCabin(
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                0,
                Color.GREEN,
                null
        );

        Exception exception = assertThrows(Exception.class, cabin::decrementHumans);
    }
}