package it.polimi.galaxytrucker.Model.Utils;

import it.polimi.galaxytrucker.Model.Tiles.Engine;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
class EngineJSONParserTest {

    @Test
    void parse() throws Exception {
        ArrayList<Engine> parsed = EngineJSONParser.parse();
        System.out.println(parsed.toString());
    }
}