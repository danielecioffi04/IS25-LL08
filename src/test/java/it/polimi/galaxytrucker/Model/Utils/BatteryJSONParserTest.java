package it.polimi.galaxytrucker.Model.Utils;

import it.polimi.galaxytrucker.Model.Tiles.BatteryComponent;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BatteryJSONParserTest {

    @Test
    void parse() throws Exception {
        ArrayList<BatteryComponent> parsed = BatteryJSONParser.parse();
        System.out.println(parsed.toString());
    }
}