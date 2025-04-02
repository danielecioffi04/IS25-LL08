package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.StructuralModule;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class StructuralModuleJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(() -> {
            StructuralModuleJSONParser.parse();
        });

        ArrayList<StructuralModule> parsed = StructuralModuleJSONParser.parse();
        System.out.println(parsed.toString());
    }
}