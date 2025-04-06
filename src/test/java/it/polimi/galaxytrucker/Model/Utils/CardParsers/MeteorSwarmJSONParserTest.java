package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Cards.MeteorSwarm;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class MeteorSwarmJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(() -> {
            MeteorSwarmJSONParser.parse();
        });

        ArrayList<MeteorSwarm> parsed = MeteorSwarmJSONParser.parse();
        System.out.println(parsed.toString());
    }
}