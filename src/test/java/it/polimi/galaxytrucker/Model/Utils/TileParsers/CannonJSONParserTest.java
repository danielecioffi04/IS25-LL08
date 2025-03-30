package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.Cannon;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

class CannonJSONParserTest {

    @Test
    void parse() throws Exception {
        ArrayList<Cannon> parsed = CannonJSONParser.parse();
        System.out.println(parsed.toString());
        //WIP
    }
}