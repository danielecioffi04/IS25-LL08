package it.polimi.galaxytrucker;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class GUILauncher extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/menu/JoinOptionMenu.fxml"));   //first class to get displayed
        Scene sceneStartGame = new Scene(root);     //first scene: StartGame
        stage.setScene(sceneStartGame);

        stage.setResizable(false);

        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}