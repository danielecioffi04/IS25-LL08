package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Cards.Planets;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class PlanetsJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(()->{
            PlanetsJSONParser.parse();
        });

        ArrayList<Planets> parsed = PlanetsJSONParser.parse();
        System.out.println(parsed.toString());


    }
}