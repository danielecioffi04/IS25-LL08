package it.polimi.galaxytrucker.Network.Client;

import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.JoinGameRequest;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.JoinGameResponse;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Utils.SocketWrapper;
import it.polimi.galaxytrucker.Network.Utils.NetworkIO;
import it.polimi.galaxytrucker.Utils.ColorParser;
import it.polimi.galaxytrucker.View.GUI.Menu.LobbyInfo;

import java.io.IOException;
import java.net.Socket;

public class Client implements NetworkIO {
    private final String hostname;
    private final int port;
    private SocketWrapper socketWrapper;

    public Client(String hostname, int port) throws IOException {
        this.hostname = hostname;
        this.port = port;
        Socket dataSocket  = new Socket(hostname, port);
        this.socketWrapper = new SocketWrapper(dataSocket);
    }

    public Response sendRequest(Request request) throws IOException, ClassNotFoundException {
        sendRequest(this.socketWrapper, request);
        return receiveResponse(this.socketWrapper);
    }
}
