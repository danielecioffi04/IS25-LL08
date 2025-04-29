package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Server.Server;
import it.polimi.galaxytrucker.View.GUI.Menu.LobbyInfo;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ConnectionControllerTest {
    private int port = 6689;

    @Test
    void start() throws IOException, ClassNotFoundException, InterruptedException {
        Server server = new Server(port);
        Thread client1 = new Thread(() -> {
            try {
                clientActions1();
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread client2 = new Thread(() -> {
            try {
                clientActions2();
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread client3 = new Thread(() -> {
            try {
                clientActions3();
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        client1.start();
        client2.start();
        client3.start();

        Controller controller = new Controller(server);
        controller.start();
        client1.join();
        client2.join();
        client3.join();
    }

    void clientActions1() throws IOException, InterruptedException {
        Thread.sleep(500);
        Client client = new Client("127.0.0.1", port);
        String response = client.joinGame();
        assertEquals(response, "No match to join");
        System.out.println(response);

        Thread.sleep(500);
        response = client.createNewGame();
        assertEquals(response, "ok");
        System.out.println(response);

        Thread.sleep(500);
        LobbyInfo lobbyInfo = new LobbyInfo(3, "learning", "", "");
        boolean ack = client.sendLobbyInfo(lobbyInfo);
        assertTrue(ack);
        System.out.println(ack);
    }

    void clientActions2() throws IOException, InterruptedException {
        Client client = new Client("127.0.0.1", port);

        Thread.sleep(1700);
        String response = client.joinGame();
        assertEquals(response, "ok");
        System.out.println(response);
    }

    void clientActions3() throws IOException, InterruptedException {
        Client client = new Client("127.0.0.1", port);

        Thread.sleep(1800);
        String response = client.joinGame();
        assertEquals(response, "ok");
        System.out.println(response);
    }
}