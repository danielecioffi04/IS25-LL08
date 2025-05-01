package it.polimi.galaxytrucker.Network.Requests.ConnectionRequests;

import it.polimi.galaxytrucker.Controller.ConnectionController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;
import it.polimi.galaxytrucker.View.GUI.Menu.LobbyInfo;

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
