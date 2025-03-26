package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BatteryComponentTest {
    BatteryComponent battery = new BatteryComponent(
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            new Connector(3, null),
            1,
            3,
            null
            );

    @Test
    void getSlots() {
        assertEquals(3, battery.getSlots());
    }

    @Test
    void getN_batteries() {
        assertEquals(1, battery.getN_batteries());
    }

    @Test
    void decrementBatteriesWhenNoBatteries() {
        Exception exception = assertThrows(Exception.class, () -> {
            battery.decrementBatteries();
            battery.decrementBatteries();
        });
    }

    @Test
    void decrementBatteries(){
        try {
            battery.decrementBatteries();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        assertEquals(0, battery.getN_batteries());
    }
}