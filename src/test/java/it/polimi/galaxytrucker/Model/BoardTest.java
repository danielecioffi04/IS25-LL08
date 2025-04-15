package it.polimi.galaxytrucker.Model;

import it.polimi.galaxytrucker.Model.Enums.CannonEngineType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Board;
import it.polimi.galaxytrucker.Model.Tiles.*;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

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

    Cannon cannon3 = new Cannon(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            CannonEngineType.SINGLE,
            null
    );

    Cannon cannon4 = new Cannon(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            CannonEngineType.SINGLE,
            null
    );

    Cannon cannon5 = new Cannon(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            CannonEngineType.SINGLE,
            null
    );

    Cannon cannon6 = new Cannon(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            CannonEngineType.SINGLE,
            null
    );

    Cannon cannon7 = new Cannon(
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

        assertThrows(Exception.class, () -> {
            board.addComponent(cannon, 8,8, 0);
        });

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
    void destroyComponent() throws Exception {
        board.addComponent(centralCabin, 7, 7, 0);
        board.addComponent(cannon, 7, 8, 0);
        board.addComponent(doubleCannon, 7, 9, 0);
        board.addComponent(cannon2, 7, 10, 0);
        board.addComponent(cannon3, 8, 10, 0);
        board.addComponent(cannon4, 8, 9, 0);
        board.addComponent(cannon5, 9, 10, 0);
        board.addComponent(cannon6, 6, 9, 0);
        board.addComponent(cannon7, 6, 8, 0);

        board.destroyComponent(7,9);

        assertNull(board.getCells()[7][9]);
        assertNull(board.getCells()[7][10]);
        assertNull(board.getCells()[8][10]);
        assertNull(board.getCells()[8][9]);
        assertNull(board.getCells()[9][10]);
        assertEquals(cannon, board.getCells()[7][8]);
        assertEquals(cannon6, board.getCells()[6][9]);
        assertEquals(cannon7, board.getCells()[6][8]);
        assertNull(board.getCells()[7][8].getRight_side().getTile());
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

    @Test
    void checkLostComponent() throws Exception {
        board.addComponent(centralCabin, 7, 7, 0);
        board.addComponent(cannon, 7, 8, 0);
        board.addComponent(doubleCannon, 7, 9, 0);
        board.addComponent(cannon2, 7, 10, 0);
        board.addComponent(cannon3, 8, 10, 0);
        board.addComponent(cannon4, 8, 9, 0);
        board.addComponent(cannon5, 9, 10, 0);

        ArrayList<Tile> tilesChecked = new ArrayList<>();

        //assertEquals(true, board.checkLostComponent(board.getCells()[6][6], tilesChecked));
    }

    StructuralModule smCentral = new StructuralModule(
            new Connector(3, null),
            new Connector(2, null),
            new Connector(1, null),
            new Connector(0, null),
            null
    );

    StructuralModule smRight = new StructuralModule(
            new Connector(3, null),
            new Connector(1, null),
            new Connector(1, null),
            new Connector(0, null),
            null
    );

    StructuralModule smLeft = new StructuralModule(
            new Connector(2, null),
            new Connector(2, null),
            new Connector(1, null),
            new Connector(0, null),
            null
    );

    StructuralModule smTop = new StructuralModule(
            new Connector(3, null),
            new Connector(2, null),
            new Connector(1, null),
            new Connector(3, null),
            null
    );

    StructuralModule smBottom = new StructuralModule(
            new Connector(3, null),
            new Connector(2, null),
            new Connector(0, null),
            new Connector(0, null),
            null
    );

    @Test
    void checkConnectors() throws Exception {
        board.addComponent(smCentral, 7, 7, 0);
        //board.addComponent(smRight, 7, 8, 0);
        board.addComponent(smLeft, 7, 6, 0);
        board.addComponent(smTop, 6, 7, 0);
        board.addComponent(smBottom, 8, 7, 0);

        //assertEquals(true, board.checkConnectors(7,7));
    }

    Engine engine = new Engine(
            new Connector(3, null),
            new Connector(2, null),
            new Connector(0, null),
            new Connector(0, null),
            CannonEngineType.SINGLE,
            null
    );

    @Test
    void isValidEngine() throws Exception {
        board.addComponent(engine, 7, 7, 0);
        board.addComponent(smCentral, 8, 7, 0);

        //assertEquals(true, board.isValidEngine(7,7));
    }

    @Test
    void isValidCannon() throws Exception {
        board.addComponent(cannon, 7, 7, 270);
        board.addComponent(smTop, 6, 7, 0);
        board.addComponent(smLeft, 7, 6, 0);
        board.addComponent(smBottom, 8, 7, 0);
        board.addComponent(smRight, 7, 8, 0);

        //assertEquals(false, board.isValidCannon(7,7));
    }

    @Test
    void countExposedConnectors() throws Exception {
        board.addComponent(centralCabin,7,7,0);
        board.addComponent(cannon,7,8,0);
        board.addComponent(doubleCannon,7,9,0);
        board.addComponent(cannon2,7,10,0);
        board.addComponent(cannon3, 8,10,0);
        board.addComponent(cannon4,9,10,0);
        board.addComponent(cannon5,9,9,0);
        board.addComponent(cannon6,9,8,0);
        board.addComponent(cannon7,8,8,0);

        assertEquals(18, board.countExposedConnectors());
    }

    @Test
    void removeTile() throws Exception {
        board.addComponent(centralCabin,7,7,0);
        board.addComponent(cannon,7,8,0);
        board.addComponent(doubleCannon,7,9,0);
        board.addComponent(cannon2,7,10,0);
        board.addComponent(cannon3, 8,10,0);
        board.addComponent(cannon4,9,10,0);
        board.addComponent(cannon5,9,9,0);
        board.addComponent(cannon6,9,8,0);
        board.addComponent(cannon7,8,8,0);

        board.removeTile(7,8);

        assertNull(board.getCells()[7][8]);
        assertNull(board.getCells()[7][7].getRight_side().getTile());
        assertNull(board.getCells()[7][9].getLeft_side().getTile());
        assertNull(board.getCells()[8][8].getTop_side().getTile());
        assertNull(cannon.getLeft_side().getTile());
        assertNull(cannon.getRight_side().getTile());
        assertNull(cannon.getBottom_side().getTile());
    }
}