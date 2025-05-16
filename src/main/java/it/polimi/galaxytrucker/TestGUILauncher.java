package it.polimi.galaxytrucker;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.GUI.gameBoard.GameBoardController;
import it.polimi.galaxytrucker.GUI.menu.LobbyInfo;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.JoinGameRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.FixErrorsRequests.EndFixingRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.EndShipRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.JoinGameResponse;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class TestGUILauncher extends Application {
    private static String hostname;
    private static int port;

    @Override
    public void start(Stage stage) throws IOException, InterruptedException {
        Client client = new Client(hostname, port);
        Client client2 = new Client(hostname, port);

        CreateGameResponse response = (CreateGameResponse) client.sendRequest(new CreateGameRequest(new LobbyInfo(2, "learning", "Chiara", "red")));
        JoinGameResponse response2 = (JoinGameResponse) client2.sendRequest(new JoinGameRequest("Daniele", Color.YELLOW));
        client2.sendRequest(new EndShipRequest(2));

        Thread.sleep(2000); //For test purposes
        client2.sendRequest(new EndFixingRequest());

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/gameBoard/GameBoard.fxml"));
        Parent root = loader.load();

        GUIController controller = loader.getController();
        controller.setClient(client);
        ((GameBoardController) controller).postInitialize();

        Scene sceneStartGame = new Scene(root);
        stage.setScene(sceneStartGame);

        stage.setResizable(false);

        stage.show();

    }

    public static void main(String[] args) {
        hostname = args[0];
        port = Integer.parseInt(args[1]);
        launch();
    }
}