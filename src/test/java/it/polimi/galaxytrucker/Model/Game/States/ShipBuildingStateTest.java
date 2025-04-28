package it.polimi.galaxytrucker.Model.Game.States;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Enums.StartingPoint;
import it.polimi.galaxytrucker.Model.Game.Board;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.TileDeck;
import it.polimi.galaxytrucker.Model.Tiles.Tile;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class ShipBuildingStateTest {
    Model model;
    Random rand = new Random();

    public ShipBuildingStateTest() throws Exception {
        String username1 = "Daniele";
        String username2 = "Chiara";
        String username3 = "K";

        Color color1 = Color.BLUE;
        Color color2 = Color.GREEN;
        Color color3 = Color.RED;

        HashMap<String, Color> playerColors = new HashMap<>();
        playerColors.put(username1, color1);
        playerColors.put(username2, color2);
        playerColors.put(username3, color3);

        model = Model.instance(MatchType.LEVEL_TWO, playerColors);
    }

    @Test
    void handleAction() throws Exception {
        ExecutorService executor = Executors.newCachedThreadPool();
        executor.submit(() -> {
            try {
                createShips();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        model.setCurrentState(new it.polimi.galaxytrucker.Model.Game.States.ShipBuildingState());
        model.getCurrentState().handleAction();
    }

    void createShips() throws InterruptedException {
        ExecutorService executor1 = Executors.newCachedThreadPool();
        ExecutorService executor2 = Executors.newCachedThreadPool();
        ExecutorService executor3 = Executors.newCachedThreadPool();
        executor1.submit(() -> {
            try {
                ship1(1, Color.BLUE, "Daniele");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        executor2.submit(() -> {
            try {
                ship1(2, Color.GREEN, "Chiara");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        executor3.submit(() -> {
            try {
                ship1(3, Color.RED, "K");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        executor1.awaitTermination(360000, TimeUnit.MILLISECONDS);
    }

    void ship1(int boardNumber, Color color, String username) throws Exception {
        TileDeck tileDeck = model.getTileDeck();

        Board board = new Board(color, MatchType.LEVEL_TWO);

        for(int i=1 ; i<7 ; i++){
            Thread.sleep(rand.nextInt(10000));
            System.out.println("Board " + boardNumber + ": adding component in 7-"+(7+i));
            Tile randomTile = tileDeck.getRandomTile();
            try {
                board.addComponent(randomTile, 7, 7+i, 0);
            } catch (Exception e) {
                System.out.println(e.getMessage());
                board.addComponent(randomTile, 7, 7-i+3, 0);
            }
            System.out.println("Board " + boardNumber+": added");
        }

        System.out.println("Board " + boardNumber+": ship ended! Flipping");
        ((it.polimi.galaxytrucker.Model.Game.States.ShipBuildingState) model.getCurrentState()).getHourglass().flip();
        StartingPoint startingPoint;
        if(boardNumber == 0) startingPoint = StartingPoint.FIRST;
        else if(boardNumber == 1) startingPoint = StartingPoint.SECOND;
        else if(boardNumber == 2) startingPoint = StartingPoint.THIRD;
        else startingPoint = StartingPoint.FOURTH;
        model.getCardboard().insertPlayer(Model.instance().findPlayer(username), startingPoint);
        model.setBoard(Model.instance().findPlayer(username), board);
    }


}