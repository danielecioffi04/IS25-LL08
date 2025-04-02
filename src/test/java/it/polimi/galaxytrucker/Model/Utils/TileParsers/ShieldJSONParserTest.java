package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.Shield;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
class ShieldJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(() -> {
            ShieldJSONParser.parse();
        });

        ArrayList<Shield> parsed = ShieldJSONParser.parse();

        System.out.println(parsed.toString());
    }
}