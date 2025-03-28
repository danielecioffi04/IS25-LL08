package it.polimi.galaxytrucker.Model.Utils;

import it.polimi.galaxytrucker.Model.Tiles.Cannon;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CannonJSONParserTest {

    @Test
    void parse() throws Exception {
        ArrayList<Cannon> parsed = CannonJSONParser.parse();
        System.out.println(parsed.toString());
        //WIP
    }
}