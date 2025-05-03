package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.LobbyReadyMessage;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.JoinGameRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.JoinGameResponse;
import it.polimi.galaxytrucker.Network.Responses.Utils.JoinGameResponseCause;
import it.polimi.galaxytrucker.Network.Server.Server;
import it.polimi.galaxytrucker.Utils.ColorParser;
import it.polimi.galaxytrucker.GUI.menu.LobbyInfo;
import org.junit.jupiter.api.*;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ConnectionControllerTest {
    private static Server server;
    private static int port = 65478;
    private static String hostname = "localhost";
    private static Client c1;
    private static Client c2;
    private static Client c3;
    private static Thread t;

    @BeforeAll
    static void initServer() throws IOException, InterruptedException {
        server = new Server(port);
        MainController mainController = new MainController(server);
        t = new Thread(()->{
            try {
                mainController.start();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        t.start();
    }

    @Test
    @Order(1)
    void joinGame0() throws IOException, ClassNotFoundException {
        c1 = new Client(hostname, port);
        String username = "Daniele";
        String color = "Yellow";

        JoinGameResponse response = (JoinGameResponse) c1.sendRequest(new JoinGameRequest(username, ColorParser.parseString(color)));
        assertFalse(response.isOk());
        assertEquals(response.getCause(), JoinGameResponseCause.NO_LOBBY);
    }

    @Test
    @Order(2)
    void createNewGame() throws IOException, ClassNotFoundException {
        LobbyInfo lobbyInfo = new LobbyInfo(2, "learning", "Daniele", "yellow");

        CreateGameResponse response = (CreateGameResponse) c1.sendRequest(new CreateGameRequest(lobbyInfo));
        assertTrue(response.isOk());
        assertEquals(ConnectionController.getInstance().getMatchType(), MatchType.LEARNING);
        assertTrue(ConnectionController.getInstance().isMatchCreated());
        assertTrue(Server.isUsernameTaken("Daniele"));
        assertTrue(Server.isColorTaken(ColorParser.parseString("yellow")));
    }

    @Test
    @Order(3)
    void joinGame1() throws IOException, ClassNotFoundException {
        c2 = new Client(hostname, port);
        String username = "Daniele";
        String color = "Yellow";

        JoinGameResponse response = (JoinGameResponse) c2.sendRequest(new JoinGameRequest(username, ColorParser.parseString(color)));
        assertFalse(response.isOk());
        assertEquals(response.getCause(), JoinGameResponseCause.USERNAME_AND_COLOR_TAKEN);

        color = "red";
        response = (JoinGameResponse) c2.sendRequest(new JoinGameRequest(username, ColorParser.parseString(color)));
        assertFalse(response.isOk());
        assertEquals(response.getCause(), JoinGameResponseCause.USERNAME_TAKEN);

        username = "Chiara";
        response = (JoinGameResponse) c2.sendRequest(new JoinGameRequest(username, ColorParser.parseString(color)));
        assertTrue(response.isOk());
        assertNull(response.getCause());
    }

    @Test
    @Order(4)
    void joinGame2() throws IOException, InterruptedException {
        c3 = new Client(hostname, port);
        String username = "Daniele";
        String color = "Yellow";

        JoinGameResponse response = (JoinGameResponse) c3.sendRequest(new JoinGameRequest(username, ColorParser.parseString(color)));
        assertFalse(response.isOk());
        assertEquals(response.getCause(), JoinGameResponseCause.FULL);
        t.join();
    }
}