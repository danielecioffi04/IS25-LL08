package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Enums.StartingPoint;
import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidStartingPoint;
import it.polimi.galaxytrucker.Model.Game.Exceptions.PlayerAlreadyInsertedInCardboardException;
import org.junit.jupiter.api.*;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class CardboardTest {
    Model model;
    Cardboard cardboard;

    public CardboardTest() throws Exception {
        String username1 = "Daniele";
        String username2 = "Chiara";
        String username3 = "K";
        String username4 = "Galimba";

        Color color1 = Color.GREEN;
        Color color2 = Color.BLUE;
        Color color3 = Color.RED;
        Color color4 = Color.YELLOW;

        HashMap<String, Color> playerColors = new HashMap<>();
        playerColors.put(username1, color1);
        playerColors.put(username2, color2);
        playerColors.put(username3, color3);
        playerColors.put(username4, color4);

        model = Model.instance(MatchType.LEVEL_TWO, playerColors);
        cardboard = model.getCardboard();
    }

    @Test
    @Order(1)
    void insertPlayer() {
        cardboard.insertPlayer("Daniele", StartingPoint.FIRST);
        assertEquals(0, model.findPlayer("Daniele").getPosition());

        cardboard.insertPlayer("Chiara", StartingPoint.SECOND);
        assertEquals(21, model.findPlayer("Chiara").getPosition());

        assertThrows(PlayerAlreadyInsertedInCardboardException.class, () -> {
            cardboard.insertPlayer("Chiara", StartingPoint.SECOND);
        });

        cardboard.insertPlayer("K", StartingPoint.THIRD);
        assertEquals(19, model.findPlayer("K").getPosition());

        assertThrows(InvalidStartingPoint.class, ()->{
            cardboard.insertPlayer("Galimba", StartingPoint.THIRD);
        });

        cardboard.insertPlayer("Galimba", StartingPoint.FOURTH);
        assertEquals(18, model.findPlayer("Galimba").getPosition());
    }

    @Test
    @Order(2)
    void incrementPosition() {
        cardboard.incrementPosition("Daniele", 2);
        assertEquals(2, model.findPlayer("Daniele").getPosition());
        assertEquals(cardboard.getLeader(), model.findPlayer("Daniele"));

        cardboard.incrementPosition("Chiara", 3);
        assertEquals(0, model.findPlayer("Chiara").getPosition());
        assertEquals(cardboard.getLeader(), model.findPlayer("Daniele"));

        cardboard.incrementPosition("Chiara", 3);
        assertEquals(4, model.findPlayer("Chiara").getPosition());
        assertEquals(cardboard.getLeader(), model.findPlayer("Chiara"));

        cardboard.incrementPosition("Galimba", 10);
        assertEquals(7, model.findPlayer("Galimba").getPosition());
        assertEquals(cardboard.getLeader(), model.findPlayer("Galimba"));
    }

    @Test
    @Order(3)
    void decrementPosition() {
        cardboard.decrementPosition("Galimba", 4);
        assertEquals(1, model.findPlayer("Galimba").getPosition());
        assertEquals(cardboard.getLeader(), model.findPlayer("Chiara"));
    }

    @Test
    @Order(4)
    void getPlayers(){
        cardboard.getPlayers();
        cardboard.printPlayerPositions();
        System.out.println("\n");
        assertEquals(cardboard.getLeader(), cardboard.getPlayers().getFirst());

        cardboard.incrementPosition("Galimba", 5);
        cardboard.getPlayers();
        cardboard.printPlayerPositions();
        System.out.println("\n");
        assertEquals(cardboard.getLeader(), cardboard.getPlayers().getFirst());

        cardboard.incrementPosition("Galimba", 16);
        cardboard.getPlayers();
        cardboard.printPlayerPositions();
        System.out.println("\n");
        assertEquals(cardboard.getLeader(), cardboard.getPlayers().getFirst());
        assertFalse(cardboard.getPlayers().contains(model.findPlayer("K")));
        assertTrue(cardboard.getLosers().contains(model.findPlayer("K")));
    }
}