package it.polimi.galaxytrucker.Network.Requests.ConnectionRequests;

import it.polimi.galaxytrucker.Controller.ConnectionController;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

public class JoinGameRequest extends Request {
    private String username;
    private Color color;

    public JoinGameRequest(String username, Color color) {
        super();
        this.username = username;
        this.color = color;
    }

    public String getUsername() {
        return username;
    }

    public Color getColor() {
        return color;
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        ConnectionController connectionController = ConnectionController.getInstance();
        return connectionController.joinGame(clientHandler, this);
    }
}
