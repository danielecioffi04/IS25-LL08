package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.LifeSupportSystem;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class LifeSupportJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(() -> {
            LifeSupportJSONParser.parse();
        });

        ArrayList<LifeSupportSystem> parsed = LifeSupportJSONParser.parse();
        System.out.println(parsed.toString());
    }
}