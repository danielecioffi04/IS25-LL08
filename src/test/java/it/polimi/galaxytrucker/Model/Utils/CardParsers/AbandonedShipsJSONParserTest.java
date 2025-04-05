package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Cards.AbandonedShip;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class AbandonedShipsJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(() -> {
            AbandonedShipsJSONParser.parse();
        });

        ArrayList<AbandonedShip> parsed = AbandonedShipsJSONParser.parse();
        System.out.println(parsed.toString());

    }
}