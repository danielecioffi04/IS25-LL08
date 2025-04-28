package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Game.States.FixErrorsState;
import it.polimi.galaxytrucker.Model.Game.States.ShipBuildingState;
import it.polimi.galaxytrucker.Model.Tiles.Tile;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {
    private Random rand = new Random();
    private Model model;

    public ModelTest() throws Exception {
        String username1 = "Daniele";
        String username2 = "Chiara";
        String username3 = "K";

        Color color1 = Color.GREEN;
        Color color2 = Color.BLUE;
        Color color3 = Color.RED;

        HashMap<String, Color> playerColors = new HashMap<>();
        playerColors.put(username1, color1);
        playerColors.put(username2, color2);
        playerColors.put(username3, color3);

        model = Model.instance(MatchType.LEVEL_TWO, playerColors);
    }

    @Test
    void testGame() throws InterruptedException {
        model.setCurrentState(new ShipBuildingState());
        ExecutorService executor = Executors.newCachedThreadPool();
        executor.submit(() -> {
            try {
                createShips();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        model.getCurrentState().handleAction();
        executor.shutdown();
        executor.awaitTermination(60, TimeUnit.SECONDS);
        //model.getCurrentState().nextState();

        ExecutorService fixErrors = Executors.newCachedThreadPool();
        fixErrors.submit(()->{
            try {
                fixErrors("Daniele");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        if(model.getCurrentState() instanceof FixErrorsState) System.out.println("errors state");
        else System.out.println("ERROR");
        boolean res = model.getCurrentState().handleAction();
        assertTrue(res);
    }

    void createShips() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        executor.submit(()->{
            try {
                ship("Daniele", Color.GREEN);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        executor.submit(()->{
            ship2("Chiara", Color.BLUE);
        });
        executor.submit(()->{
            ship2("K", Color.RED);
        });

        executor.shutdown();
        executor.awaitTermination(60, TimeUnit.SECONDS);
    }

    void ship(String username, Color color) throws InterruptedException {
        TileDeck tileDeck = model.getTileDeck();
        Tile t = null;

        Board board = new Board(color, MatchType.LEVEL_TWO);

        Thread.sleep(5000);
        t = tileDeck.getTile("/Images/Tiles/GT-new_tiles_16_for web4");
        board.addComponent(
                t,
                7, 8, 0
        );
        tileDeck.removeTile(t);
        System.out.println("Board " + username + ": added component");

        Thread.sleep(5000);
        t = tileDeck.getTile("/Images/Tiles/GT-new_tiles_16_for web113");
        board.addComponent(
                t,
                7, 9, 0
        );
        tileDeck.removeTile(t);
        System.out.println("Board " + username + ": added component");

        Thread.sleep(5000);
        t = tileDeck.getTile("/Images/Tiles/GT-new_tiles_16_for web80");
        board.addComponent(
                t,
                8, 7, 90
        );
        tileDeck.removeTile(t);
        System.out.println("Board " + username + ": added component");

        Thread.sleep(5000);
        t = tileDeck.getTile("/Images/Tiles/GT-new_tiles_16_for web46");
        board.addComponent(
                t,
                6, 8, 0
        );
        tileDeck.removeTile(t);
        System.out.println("Board " + username + ": added component");

        Thread.sleep(5000);
        t = tileDeck.getTile("/Images/Tiles/GT-new_tiles_16_for web50");
        board.addComponent(
                t,
                6, 9, 0
        );
        tileDeck.removeTile(t);
        System.out.println("Board " + username + ": added component");

        System.out.println("Board " + username+": ship ended! Flipping");
        ((ShipBuildingState) model.getCurrentState()).getHourglass().flip();
        //model.setStartingPoint(username, 1);
        model.setBoard(Model.instance().findPlayer(username), board);
    }

    void ship2(String username, Color color){
        Board board = new Board(color, MatchType.LEVEL_TWO);

        System.out.println("Board " + username+": ship ended! Flipping");
        ((ShipBuildingState) model.getCurrentState()).getHourglass().flip();
        //model.setStartingPoint(username, 1);
        model.setBoard(Model.instance().findPlayer(username), board);
    }

    void fixErrors(String username) throws InterruptedException {
        Board board = model.getBoard(username);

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