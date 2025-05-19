package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.JoinGameRequest;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.GetUsernameAndColorRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.JoinGameResponse;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.GetUsernameAndColorResponse;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Responses.Utils.JoinGameResponseCause;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;
import it.polimi.galaxytrucker.Network.Server.Server;
import it.polimi.galaxytrucker.Utils.ColorParser;
import it.polimi.galaxytrucker.GUI.menu.LobbyInfo;

/**
 * ConnectionController is a singleton class responsible for managing connections and
 * game creation or joining logic in a server environment. It handles requests from
 * clients to create or join a game and ensures proper synchronization of game state
 * between multiple clients.
 */
public class ConnectionController extends Controller{
    private static ConnectionController instance;
    private boolean matchCreated = false;
    private int currentPlayers = 0;
    private MatchType matchType;
    private int maxPlayers;
    private boolean matchReady = false;

    private ConnectionController(Server server) {
        super(server);
    }

    public static synchronized ConnectionController getInstance(Server server){
        if(instance == null) instance = new ConnectionController(server);
        return instance;
    }

    public static synchronized ConnectionController getInstance(){
        return instance;
    }

    public boolean isMatchCreated() {
        return matchCreated;
    }

    public int getCurrentPlayers() {
        return currentPlayers;
    }

    public MatchType getMatchType() {
        return matchType;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public boolean isMatchReady() {
        return matchReady;
    }

    public CreateGameResponse createNewGame(ClientHandler clientHandler, CreateGameRequest createGameRequest){
        CreateGameResponse response;
        String requestID = createGameRequest.getRequestID();

        if(matchCreated) response = new CreateGameResponse(requestID,false);
        else{
            response = new CreateGameResponse(requestID, true);

            this.currentPlayers++;
            this.maxPlayers = createGameRequest.getLobbyInfo().getPlayers();

            LobbyInfo lobbyInfo = createGameRequest.getLobbyInfo();
            clientHandler.setUsername(lobbyInfo.getUsername());
            clientHandler.setColor(ColorParser.parseString(lobbyInfo.getColorChoice()));
            if(lobbyInfo.getFlightChoice().equals("learning")) this.matchType = MatchType.LEARNING;
            else this.matchType = MatchType.LEVEL_TWO;

            matchCreated = true;
        }

        return response;
    }

    public JoinGameResponse joinGame(ClientHandler clientHandler, JoinGameRequest joinGameRequest){
        String requestID = joinGameRequest.getRequestID();

        if(!matchCreated) return new JoinGameResponse(requestID, false, false, JoinGameResponseCause.NO_LOBBY);

        if(matchReady) return new JoinGameResponse(requestID, false, false, JoinGameResponseCause.FULL);

        JoinGameResponseCause joinGameResponseCause = null;
        if(Server.isUsernameTaken(joinGameRequest.getUsername()) && Server.isColorTaken(joinGameRequest.getColor())){
            joinGameResponseCause = JoinGameResponseCause.USERNAME_AND_COLOR_TAKEN;
            return new JoinGameResponse(requestID, false, false, joinGameResponseCause);
        }
        else if(Server.isUsernameTaken(joinGameRequest.getUsername())){
            joinGameResponseCause = JoinGameResponseCause.USERNAME_TAKEN;
            return new JoinGameResponse(requestID, false, false, joinGameResponseCause);
        }
        else if(Server.isColorTaken(joinGameRequest.getColor())){
            joinGameResponseCause = JoinGameResponseCause.COLOR_TAKEN;
            return new JoinGameResponse(requestID, false, false, joinGameResponseCause);
        }
        else {
            clientHandler.setUsername(joinGameRequest.getUsername());
            clientHandler.setColor(joinGameRequest.getColor());
            currentPlayers++;

            boolean canSkipLoading = false;

            if(currentPlayers == maxPlayers){
                ShipBuildingController.getInstance(getServer());
                matchReady = true;
                canSkipLoading = true;
            }
            return new JoinGameResponse(requestID, true, canSkipLoading, joinGameResponseCause);
        }
    }

    public Response getUsernameAndColor(ClientHandler clientHandler, GetUsernameAndColorRequest request){
        String username = clientHandler.getUsername();
        Color color = clientHandler.getColor();

        return new GetUsernameAndColorResponse(request.getRequestID(), username, color);
    }
}
