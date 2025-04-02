package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.CargoHold;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CargoHoldJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(() -> {
            CargoHoldJSONParser.parse();
        });

        ArrayList<CargoHold> parsed = CargoHoldJSONParser.parse();

        System.out.println(parsed.toString());

    }
}