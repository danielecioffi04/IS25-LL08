package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Cards.CombatZone;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CombatZonesJSONParserTest {

    @Test
    void parse() throws Exception {
        assertAll(()->{
            CombatZonesJSONParser.parse();
        });

        ArrayList<CombatZone> parsed = CombatZonesJSONParser.parse();
        System.out.println(parsed.toString());
    }
}