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
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/StartGame.fxml"));   //first class to get displayed
        Scene sceneStartGame = new Scene(root);     //first scene: StartGame
        stage.setScene(sceneStartGame);
        stage.show();
        stage.setMinHeight(550);
        stage.setMinWidth(900);
    }

    public static void main(String[] args) {
        launch();
    }
}