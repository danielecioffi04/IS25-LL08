package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Cards.Smugglers;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class SmugglersJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(()->{
            SmugglersJSONParser.parse();
        });

        ArrayList<Smugglers> parsed = SmugglersJSONParser.parse();
        System.out.println(parsed.toString());


    }
}