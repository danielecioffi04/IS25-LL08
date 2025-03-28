package it.polimi.galaxytrucker.Model.Tiles.Utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConnectorTest {
    Connector con = new Connector(0, null);
    Connector con2 = new Connector(1, null);
    Connector con3 = new Connector(2, null);
    Connector con4 = new Connector(3, null);
    Connector con5 = new Connector(4, null);
    Connector con6 = new Connector(-1, null);

    ConnectorTest() throws Exception {
    }

    @Test
    void getTile() {
        //WIP
    }

    @Test
    void setTile() {
        //WIP
    }

    @Test
    void getNumber() {
        assertTrue(con.getNumber() >= 0 && con.getNumber() <=3);
        assertTrue(con2.getNumber() >= 0 && con.getNumber() <=3);
        assertTrue(con3.getNumber() >= 0 && con.getNumber() <=3);
        assertTrue(con4.getNumber() >= 0 && con.getNumber() <=3);
        assertTrue(con5.getNumber() >= 0 && con.getNumber() <=3);
        assertTrue(con6.getNumber() >= 0 && con.getNumber() <=3);
    }
}