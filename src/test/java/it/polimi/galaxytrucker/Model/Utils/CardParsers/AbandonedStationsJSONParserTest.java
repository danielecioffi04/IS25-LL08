package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Cards.AbandonedShip;
import it.polimi.galaxytrucker.Model.Cards.AbandonedStation;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class AbandonedStationsJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(()->{
           AbandonedStationsJSONParser.parse();
        });

        ArrayList<AbandonedStation> parsed = AbandonedStationsJSONParser.parse();
        System.out.println(parsed.toString());
    }
}