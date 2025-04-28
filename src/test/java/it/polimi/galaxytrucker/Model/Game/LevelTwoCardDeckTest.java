package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Cards.Card;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class LevelTwoCardDeckTest {
    static CardDeck deckTwo;

    @BeforeAll
    static void setup() throws Exception {
        deckTwo = CardDeck.createInstance(MatchType.LEVEL_TWO);
    }

    @Test
    void createDeck() {
        System.out.println(deckTwo.getTravelDeck());

        assertEquals(12, deckTwo.getTravelDeck().size());
    }

    @Test
    void shuffle() {
        ArrayList<Card> temp = (ArrayList<Card>) deckTwo.getTravelDeck().clone();

        deckTwo.shuffle();

        boolean check = false;
        for(int i=0 ; i<deckTwo.getTravelDeck().size() && !check; i++){
            if(deckTwo.getTravelDeck().get(i) != temp.get(i)) check = true;
        }
        assertTrue(check);
    }

    @Test
    void getMatchType() {
        assertEquals(MatchType.LEVEL_TWO, deckTwo.getMatchType());
    }

    @Test
    void getPiles() {
        for(Card[] card : deckTwo.getPiles()){
            for(Card c : card){
                System.out.println(c.toString());
                assertNotEquals(null, c);
            }
        }

    }
}