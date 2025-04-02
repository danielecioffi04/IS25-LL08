package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.Cannon;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertAll;

class CannonJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(() -> {
            CannonJSONParser.parse();
        });

        ArrayList<Cannon> parsed = CannonJSONParser.parse();
        System.out.println(parsed.toString());
    }
}