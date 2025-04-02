package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.Cabin;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertAll;

class CabinJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(() -> {
            CabinJSONParser.parse();
        });

        ArrayList<Cabin> parsed = CabinJSONParser.parse();
        System.out.println(parsed.toString());
    }
}