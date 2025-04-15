package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CentralCabinTest{
    CentralCabin cabin = new CentralCabin(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            Color.GREEN,
            null
    );

    public CentralCabinTest() throws Exception {
    }

    @Test
    void getColor() {
        assertEquals(Color.GREEN, cabin.getColor());
    }

    @Test
    void getN_humans() {
        assertEquals(0, cabin.getN_humans());
    }

    @Test
    void setN_Humans() throws Exception {
        cabin.setN_humans(2);
        assertEquals(2, cabin.getN_humans());

        cabin.setN_humans(1);
        assertEquals(1, cabin.getN_humans());

        assertThrows(Exception.class, ()->{
            cabin.setN_humans(-1);
        });

        assertThrows(Exception.class, ()->{
            cabin.setN_humans(3);
        });
    }

    @Test
    void decrementHumans() throws Exception {
        cabin.setN_humans(2);
        cabin.decrementHumans();
        assertEquals(1, cabin.getN_humans());
    }
}