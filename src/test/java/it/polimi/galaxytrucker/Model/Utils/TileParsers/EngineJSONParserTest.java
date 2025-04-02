package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.Engine;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertAll;

class EngineJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(() -> {
            EngineJSONParser.parse();
        });

        ArrayList<Engine> parsed = EngineJSONParser.parse();
        System.out.println(parsed.toString());
    }
}