package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class SpecialCargoHoldTest {
    SpecialCargoHold cargoHold = new SpecialCargoHold(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            3,
            null
    );

    SpecialCargoHoldTest() throws Exception {
    }

//    @Test
//    void addGoods() throws Exception {
//        HashMap<Color, Integer> goods = new HashMap<Color, Integer>();
//        goods.put(Color.RED, 2);
//
//        cargoHold.addGoods(goods);
//        assertTrue(cargoHold.getGoods().equals(goods));
//
//        goods.put(Color.BLUE, 1);
//        assertThrows(Exception.class, ()->{
//           cargoHold.addGoods(goods);
//        });
//    }
}