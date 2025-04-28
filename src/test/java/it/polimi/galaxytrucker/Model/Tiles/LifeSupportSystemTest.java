package it.polimi.galaxytrucker.Model.Tiles;


import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import it.polimi.galaxytrucker.Model.Enums.Color;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

class LifeSupportSystemTest {

    @Test
    void getColor() throws Exception {
        LifeSupportSystem lss = new LifeSupportSystem(
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                Color.PURPLE,
                null
        );

        assertEquals(Color.PURPLE, lss.getColor());

        assertThrows(Exception.class, ()->{
            LifeSupportSystem lss2 = new LifeSupportSystem(
                    new Connector(3, null),
                    new Connector(3, null),
                    new Connector(3, null),
                    new Connector(3, null),
                    Color.WHITE,
                    null
            );
        });
    }
}