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
        ArrayList<Player> orderedPlayers = model.getPlayers();
        String[] playerNames = new String[orderedPlayers.size()];
        int[] totalPoints = new int[orderedPlayers.size()];
        int[] cardPoints = new int[orderedPlayers.size()];
        int[] lostComponents = new int[orderedPlayers.size()];
        int[] positionPoints = new int[orderedPlayers.size()];
        int[] saleOfGoods = new int[orderedPlayers.size()];
        int[] bestLookingShipPoints = new int[orderedPlayers.size()];

        int finalPositionPoints;
        if(model.getMatchType() == MatchType.LEVEL_TWO){ finalPositionPoints = 8;}
        else{finalPositionPoints = 4;}

        int bestLookingShip;
        if(model.getMatchType() == MatchType.LEVEL_TWO){ bestLookingShip = 4;}
        else{bestLookingShip = 2;}

        int minExposedConnectors = 512;

        int i = 0;
        for (Player player : orderedPlayers) {
            playerNames[i] = player.getUsername();//add name
            cardPoints[i] = player.getCredits();

            //add not used reserved components to lost components
            if(player.getBoard().getReservingComponent1() != null) {
                player.getBoard().setCountLostComponents(player.getBoard().getCountLostComponents() + 1);
            }

            if(player.getBoard().getReservingComponent2() != null) {
                player.getBoard().setCountLostComponents(player.getBoard().getCountLostComponents() + 1);
            }

            //add lost components to the list
            lostComponents[i] = player.getBoard().getCountLostComponents();

            //count the new credits
            player.setCredits(player.getCredits() - player.getBoard().getCountLostComponents());

            //set positionPoints
            positionPoints[i] = finalPositionPoints;
            player.setCredits(player.getCredits() + finalPositionPoints);
            if(model.getMatchType() == MatchType.LEVEL_TWO){finalPositionPoints -= 2;}
            else{finalPositionPoints -= 1;}

            //sale of goods
            saleOfGoods[i] = player.getBoard().saleOfGoods();
            player.setCredits(player.getCredits() + saleOfGoods[i]);

            //find minimum numbers of exposed connectors
            if(player.getBoard().countExposedConnectors() < minExposedConnectors) {
                minExposedConnectors = player.getBoard().countExposedConnectors();
            }

            i++;
        }

        i = 0;
        for (Player player : orderedPlayers) {
            if(player.getBoard().countExposedConnectors() == minExposedConnectors) {
                player.setCredits(player.getCredits() + bestLookingShip);
                bestLookingShipPoints[i] = bestLookingShip;
                totalPoints[i] = player.getCredits();
            }
            i++;
        }

        return new GetPlayersCreditsResponse(request.requestID, playerNames, totalPoints, cardPoints, lostComponents, positionPoints, saleOfGoods, bestLookingShipPoints);
    }
}
