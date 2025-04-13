package it.polimi.galaxytrucker.Model;

import it.polimi.galaxytrucker.Enums.CannonEngineType;
import it.polimi.galaxytrucker.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Board;
import it.polimi.galaxytrucker.Model.Tiles.Cannon;
import it.polimi.galaxytrucker.Model.Tiles.CentralCabin;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    Board board = new Board();

    CentralCabin centralCabin = new CentralCabin(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            Color.GREEN,
            null
            );

    Cannon cannon = new Cannon(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            CannonEngineType.SINGLE,
            null
        );

    Cannon cannon2 = new Cannon(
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

    BoardTest() throws Exception {
    }

    @Test
    void addComponent() throws Exception {
        board.addComponent(centralCabin, 7, 7, 0);
        assertEquals(centralCabin ,board.getCells()[7][7]);

        board.addComponent(cannon, 7, 8, 90);
        assertEquals(cannon, board.getCells()[7][8]);

        assertThrows(Exception.class, ()->{
            board.addComponent(cannon, 7, 7, 0);
        });

        assertThrows(Exception.class, ()->{
            board.addComponent(cannon, 9, 7, 0);
        });

        assertThrows(Exception.class, ()->{
            board.addComponent(cannon, 12, 12, 0);
        });

        assertThrows(Exception.class, ()->{
            board.addComponent(cannon, 5, 4, 0);
        });

        assertThrows(Exception.class, ()->{
            board.addComponent(cannon, 5, 5, 0);
        });

        assertThrows(Exception.class, ()->{
            board.addComponent(cannon, 6, 4, 0);
        });

        assertThrows(Exception.class, ()->{
            board.addComponent(cannon, 5, 7, 0);
        });

        assertEquals(cannon, board.getCells()[7][7].getRight_side().getTile());
        assertEquals(cannon, centralCabin.getRight_side().getTile());

        assertEquals(centralCabin, cannon.getLeft_side().getTile());
        assertEquals(0.5, cannon.getFirepower());
    }

    @Test
    void destroyComponent() {
        //WIP
    }

    @Test
    void getReservingComponent1() {
        assertEquals(null, board.getReservingComponent1());
    }

    @Test
    void setReservingComponent1() {
        board.setReservingComponent1(centralCabin);
        assertEquals(centralCabin, board.getReservingComponent1());
    }

    @Test
    void getReservingComponent2() {
        assertEquals(null, board.getReservingComponent2());
    }

    @Test
    void setReservingComponent2() {
        board.setReservingComponent2(centralCabin);
        assertEquals(centralCabin, board.getReservingComponent2());
    }

    @Test
    void getLostComponents() {
    }

    @Test
    void addLostComponent() {
    }

    @Test
    void countLostComponents() {
    }

    @Test
    void countSingleFirePower() throws Exception {
        board.addComponent(cannon, 7,7, 0);
        board.addComponent(cannon2, 7,9, 270);

        board.addComponent(doubleCannon, 7, 8, 90);

        assertEquals(1.5, board.countSingleFirePower());
    }

    @Test
    void countTotalFirePower() throws Exception {
        board.addComponent(cannon, 7,7, 0);
        board.addComponent(cannon2, 7,9, 270);

        board.addComponent(doubleCannon, 7, 8, 90);

        assertEquals(2.5, board.countTotalFirePower());
    }

    @Test
    void countSingleEnginePower() {
    }

    @Test
    void countTotalEnginePower() {
    }

    @Test
    void hasBatteries() {
    }

    @Test
    void leftProtection() {
    }

    @Test
    void rightProtection() {
    }

    @Test
    void topProtection() {
    }

    @Test
    void bottomProtection() {
    }

    @Test
    void checkPosition() {
    }
}