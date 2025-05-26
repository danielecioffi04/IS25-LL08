package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.EndGameRequests.GetPlayersCreditsRequest;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.EndGameResponses.GetPlayersCreditsResponse;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

public class EndGameController extends Controller {
    private static EndGameController instance;
    private Model model;

    public EndGameController(Server server) {
        super(server);
        model = Model.instance(ConnectionController.getInstance().getMatchType(), Server.getPlayerInfos());
    }

    public static EndGameController getInstance(Server server) {
        if(instance == null) instance = new EndGameController(server);
        return instance;
    }

    public static EndGameController getInstance() {
        return instance;
    }

    public Response getPlayersCredits(ClientHandler clientHandler, GetPlayersCreditsRequest request) {
        CopyOnWriteArrayList<Player> orderedPlayers = model.getCardboard().getOrderedPlayers();
        int arraySize = model.getPlayers().size();
        String[] playerNames = new String[arraySize];
        int[] cardPoints = new int[arraySize];
        int[] lostComponents = new int[arraySize];
        int[] positionPoints = new int[arraySize];
        double[] saleOfGoods = new double[arraySize];
        int[] bestLookingShipPoints = new int[arraySize];

        int finalPositionPoints;
        if(model.getMatchType() == MatchType.LEVEL_TWO){ finalPositionPoints = 8;}
        else{finalPositionPoints = 4;}

        int bestLookingShip;
        if(model.getMatchType() == MatchType.LEVEL_TWO){ bestLookingShip = 4;}
        else{bestLookingShip = 2;}

        int minExposedConnectors = 512;

        //players still in game
        int i = 0;

        System.out.println("Player survived: " + model.getCardboard().getOrderedPlayers().size());
        System.out.println("Player dead: " + model.getCardboard().getLosers().size());
        for (Player player : orderedPlayers) {
            playerNames[i] = player.getUsername();//add name
            cardPoints[i] = player.getCredits();

            //add not used reserved components to lost components
            if(player.getBoard().getReservingComponent1() != null) {
                player.getBoard().setCountLostComponents(player.getBoard().getCountLostComponents() + 1);
                player.getBoard().setReservingComponent1(null);
            }

            if(player.getBoard().getReservingComponent2() != null) {
                player.getBoard().setCountLostComponents(player.getBoard().getCountLostComponents() + 1);
                player.getBoard().setReservingComponent2(null);
            }

            //add lost components to the list
            lostComponents[i] = player.getBoard().getCountLostComponents();

            //set positionPoints
            if(!model.getCardboard().getLosers().contains(player)) {
                positionPoints[i] = finalPositionPoints;
                if(model.getMatchType() == MatchType.LEVEL_TWO){finalPositionPoints -= 2;}
                else{finalPositionPoints -= 1;}
            }

            //sale of goods
            saleOfGoods[i] = player.getBoard().saleOfGoods();

            //find minimum numbers of exposed connectors
            if(player.getBoard().countExposedConnectors() < minExposedConnectors && !model.getCardboard().getLosers().contains(player)) {
                minExposedConnectors = player.getBoard().countExposedConnectors();
            }

            i++;
        }

        for(Player player : model.getCardboard().getLosers()) {
            playerNames[i] = player.getUsername();//add name
            cardPoints[i] = player.getCredits();

            //add not used reserved components to lost components
            if(player.getBoard().getReservingComponent1() != null) {
                player.getBoard().setCountLostComponents(player.getBoard().getCountLostComponents() + 1);
                player.getBoard().setReservingComponent1(null);
            }

            if(player.getBoard().getReservingComponent2() != null) {
                player.getBoard().setCountLostComponents(player.getBoard().getCountLostComponents() + 1);
                player.getBoard().setReservingComponent2(null);
            }

            //add lost components to the list
            lostComponents[i] = player.getBoard().getCountLostComponents();

            //sale of goods
            saleOfGoods[i] = player.getBoard().saleOfGoods() / 2;

            positionPoints[i] = 0;

            bestLookingShipPoints[i] = 0;

            i++;
        }

        i = 0;
        for (Player player : orderedPlayers) {
            if(player.getBoard().countExposedConnectors() == minExposedConnectors && !model.getCardboard().getLosers().contains(player)) {
                bestLookingShipPoints[i] = bestLookingShip;
            }
            i++;
        }

        return new GetPlayersCreditsResponse(request.requestID, playerNames, cardPoints, lostComponents, positionPoints, saleOfGoods, bestLookingShipPoints);
    }
}
