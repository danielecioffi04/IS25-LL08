package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Cards.Card;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class LearningCardDeckTest {
    static CardDeck deckLearning;

    @BeforeAll
    static void setup() throws Exception {
        deckLearning = CardDeck.createInstance(MatchType.LEARNING);
    }

    @Test
    void createDeck() {
        System.out.println(deckLearning.getTravelDeck());

        assertEquals(8, deckLearning.getTravelDeck().size());
    }

    @Test
    void getMatchType() {
        assertEquals(MatchType.LEARNING, deckLearning.getMatchType());
    }
}