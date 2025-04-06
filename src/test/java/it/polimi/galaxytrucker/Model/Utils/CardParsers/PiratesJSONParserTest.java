package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Cards.Pirates;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
class PiratesJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(() -> {
            PiratesJSONParser.parse();
        });

        ArrayList<Pirates> parsed = PiratesJSONParser.parse();
        System.out.println(parsed.toString());


    }
}