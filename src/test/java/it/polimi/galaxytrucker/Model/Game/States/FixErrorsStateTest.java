package it.polimi.galaxytrucker.Model.Game.States;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Game.Board;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.TileDeck;
import org.controlsfx.control.tableview2.filter.filtereditor.SouthFilter;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

class FixErrorsStateTest {
    Random rand = new Random();
    private Model model;

    public FixErrorsStateTest() throws Exception {
        String username1 = "Daniele";

        Color color1 = Color.GREEN;

        HashMap<String, Color> playerColors = new HashMap<>();
        playerColors.put(username1, color1);

        model = Model.instance(MatchType.LEVEL_TWO, playerColors);
        model.setCurrentState(new FixErrorsState());
        buildShips();
    }

    private void buildShips(){
        TileDeck tileDeck = TileDeck.getInstance();

        Board board = new Board(Color.GREEN, MatchType.LEVEL_TWO);
        board.addComponent(
                tileDeck.getTile("/Images/Tiles/GT-new_tiles_16_for web4"),
                7, 8, 0
        );
        board.addComponent(
                tileDeck.getTile("/Images/Tiles/GT-new_tiles_16_for web113"),
                7, 9, 0
        );
        board.addComponent(
                tileDeck.getTile("/Images/Tiles/GT-new_tiles_16_for web80"),
                8, 7, 90
        );
        board.addComponent(
                tileDeck.getTile("/Images/Tiles/GT-new_tiles_16_for web46"),
                6, 8, 0
        );
        board.addComponent(
                tileDeck.getTile("/Images/Tiles/GT-new_tiles_16_for web50"),
                6, 9, 0
        );

        model.setBoard(Model.instance().findPlayer("Daniele"), board);
    }

    @Test
    void handleAction() {
        ExecutorService executor = Executors.newCachedThreadPool();
        executor.submit(() -> {
            try {
                fixErrors();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        boolean result = model.getCurrentState().handleAction();

        assertTrue(result);
    }

    void fixErrors() throws InterruptedException {
        Board board = model.getBoard("Daniele");

        Thread.sleep(rand.nextInt(10000));
        System.out.println("Removing engine");
        board.removeTile(8, 7);
        System.out.println("Removed");

        Thread.sleep(rand.nextInt(10000));
        System.out.println("Removing first cabin");
        board.removeTile(6, 8);
        System.out.println("Removed");

        Thread.sleep(rand.nextInt(10000));
        System.out.println("Removing second cabin");
        board.removeTile(6, 9);
        System.out.println("Removed");
    }
}