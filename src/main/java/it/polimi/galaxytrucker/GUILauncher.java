package it.polimi.galaxytrucker;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.GUI.menu.StartGameController;
import it.polimi.galaxytrucker.Network.Client.Client;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class GUILauncher extends Application {
    private static String hostname;
    private static int port;

    @Override
    public void start(Stage stage) throws IOException {
        Client client = new Client(hostname, port);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/gameBoard/GameBoard.fxml"));
        Parent root = loader.load();

        GUIController controller = loader.getController();
        controller.setClient(client);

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