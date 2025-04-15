package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Tiles.CentralCabin;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {
    Model model;

    public ModelTest() throws Exception {
        String username1 = "Daniele";
        String username2 = "Chiara";
        String username3 = "K";
        ArrayList<String> usernames = new ArrayList<>();
        usernames.add(username1);
        usernames.add(username2);
        usernames.add(username3);

        Color color1 = Color.BLUE;
        Color color2 = Color.GREEN;
        Color color3 = Color.RED;
        ArrayList<Color> colors = new ArrayList<>();
        colors.add(color1);
        colors.add(color2);
        colors.add(color3);

        model = Model.instance(MatchType.LEVEL_TWO, colors, usernames);
    }

    @Test
    void buildShips() throws Exception {
        ExecutorService executor = Executors.newCachedThreadPool();
        executor.submit(() -> {
            try {
                HourglassEndedButBoardsNotRead();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        model.buildShips();
    }

    void playersShipsDone() throws Exception {
        Thread.sleep(10000);
        model.setStartingPoint("Daniele", 3);
        model.setStartingPoint("K", 2);
        model.setStartingPoint("Chiara", 2);
        Board board = new Board();
        model.getHourglass().flip();
        board.addComponent(new CentralCabin(
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                Color.RED,
                null
        ), 7,7, 0);
        model.setBoard("Daniele", board);
        Thread.sleep(10000);
        model.setBoard("K", board);
        model.setBoard("Chiara", board);
        assertTrue(model.checkPlayerBoards());
    }

    void HourglassNotFlipped() throws InterruptedException {
        Thread.sleep(70000);
        //This test should never end
    }

    void HourglassEndedButBoardsNotRead() throws InterruptedException {
        Thread.sleep(10000);
        model.getHourglass().flip();
        assertFalse(model.checkPlayerBoards());
    }
}