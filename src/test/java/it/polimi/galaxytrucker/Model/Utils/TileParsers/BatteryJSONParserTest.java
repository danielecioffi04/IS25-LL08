package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.BatteryComponent;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

class BatteryJSONParserTest {

    @Test
    void parse() throws Exception {
        ArrayList<BatteryComponent> parsed = BatteryJSONParser.parse();
        System.out.println(parsed.toString());
    }
}