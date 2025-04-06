package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Cards.Slavers;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class SlaversJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(()->{
            SlaversJSONParser.parse();
        });

        ArrayList<Slavers> parsed = SlaversJSONParser.parse();
        System.out.println(parsed.toString());
    }
}