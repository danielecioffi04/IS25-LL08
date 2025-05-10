package it.polimi.galaxytrucker.Network.Requests.ConnectionRequests;

import it.polimi.galaxytrucker.Controller.ConnectionController;
import it.polimi.galaxytrucker.GUI.menu.LobbyInfo;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

/**
 * CreateGameRequest is a request sent by the client to initiate the creation of a new game.
 * It contains information about the game lobby, encapsulated in a `LobbyInfo` object.
 * This request is processed by the server, which determines whether a new game can be created
 * based on the current server state and configuration settings.
 */
public class CreateGameRequest extends Request {
    private LobbyInfo lobbyInfo;

    public CreateGameRequest(LobbyInfo lobbyInfo) {
        super();
        this.lobbyInfo = lobbyInfo;
    }

    public LobbyInfo getLobbyInfo() {
        return lobbyInfo;
    }

    public Response handle(ClientHandler clientHandler){
        ConnectionController connectionController = ConnectionController.getInstance();
        return connectionController.createNewGame(clientHandler, this);
    }
}
