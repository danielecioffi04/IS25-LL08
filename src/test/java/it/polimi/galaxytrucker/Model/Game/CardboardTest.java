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
        cardboard.insertPlayer(model.findPlayer("Daniele"), StartingPoint.FIRST);
        assertEquals(0, model.findPlayer("Daniele").getPosition());

        cardboard.insertPlayer(model.findPlayer("Chiara"), StartingPoint.SECOND);
        assertEquals(21, model.findPlayer("Chiara").getPosition());

        assertThrows(PlayerAlreadyInsertedInCardboardException.class, () -> {
            cardboard.insertPlayer(Model.instance().findPlayer("Chiara"), StartingPoint.SECOND);
        });

        cardboard.insertPlayer(model.findPlayer("K"), StartingPoint.THIRD);
        assertEquals(19, model.findPlayer("K").getPosition());

        assertThrows(InvalidStartingPoint.class, ()->{
            cardboard.insertPlayer(model.findPlayer("Galimba"), StartingPoint.THIRD);
        });

        cardboard.insertPlayer(model.findPlayer("Galimba"), StartingPoint.FOURTH);
        assertEquals(18, model.findPlayer("Galimba").getPosition());
    }

    @Test
    @Order(2)
    void incrementPosition() {
        cardboard.incrementPosition(model.findPlayer("Daniele"), 2);
        assertEquals(2, model.findPlayer("Daniele").getPosition());
        assertEquals(cardboard.getLeader(), model.findPlayer("Daniele"));

        cardboard.incrementPosition(model.findPlayer("Chiara"), 3);
        assertEquals(0, model.findPlayer("Chiara").getPosition());
        assertEquals(cardboard.getLeader(), model.findPlayer("Daniele"));

        cardboard.incrementPosition(model.findPlayer("Chiara"), 3);
        assertEquals(4, model.findPlayer("Chiara").getPosition());
        assertEquals(cardboard.getLeader(), model.findPlayer("Chiara"));

        cardboard.incrementPosition(model.findPlayer("galimba"), 10);
        assertEquals(7, model.findPlayer("Galimba").getPosition());
        assertEquals(cardboard.getLeader(), model.findPlayer("Galimba"));
    }

    @Test
    @Order(3)
    void decrementPosition() {
        cardboard.decrementPosition(model.findPlayer("Galimba"), 4);
        assertEquals(1, model.findPlayer("Galimba").getPosition());
        assertEquals(cardboard.getLeader(), model.findPlayer("Chiara"));
    }

    @Test
    @Order(4)
    void getOrderedPlayers(){
        cardboard.getOrderedPlayers();
        cardboard.printPlayerPositions();
        System.out.println("\n");
        assertEquals(cardboard.getLeader(), cardboard.getOrderedPlayers().getFirst());

        cardboard.incrementPosition(model.findPlayer("Galimba"), 5);
        cardboard.getOrderedPlayers();
        cardboard.printPlayerPositions();
        System.out.println("\n");
        assertEquals(cardboard.getLeader(), cardboard.getOrderedPlayers().getFirst());

        cardboard.incrementPosition(model.findPlayer("Galimba"), 16);
        cardboard.getOrderedPlayers();
        cardboard.printPlayerPositions();
        System.out.println("\n");
        assertEquals(cardboard.getLeader(), cardboard.getOrderedPlayers().getFirst());
        assertFalse(cardboard.getOrderedPlayers().contains(model.findPlayer("K")));
        assertTrue(cardboard.getLosers().contains(model.findPlayer("K")));
    }
}