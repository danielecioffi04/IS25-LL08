package it.polimi.galaxytrucker.client.gui;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class GUIMainMenuController {
    private Stage stage;
    private Scene scene;
    private Parent root;

    private static LobbyInfo lobbyInfo;
    private static String[] scenes;
    private static int currentScene = 0;

    //variable used to create an instance of the GUIMainMenuController
    private static GUIMainMenuController instance;

    public GUIMainMenuController(){
        if(scenes == null){
            lobbyInfo = new LobbyInfo();
            scenes = new String[6];
            scenes[0] = "StartGame.fxml";
            scenes[1] = "NumberOfPlayers.fxml";
            scenes[2] = "FlightMode.fxml";
            scenes[3] = "Username.fxml";
            scenes[4] = "Color.fxml";
            scenes[5] = "Loading.fxml";
        }
    }

    //create the instance of GUIMainMenuController
    public static GUIMainMenuController getInstance() {
        if (instance == null) {
            instance = new GUIMainMenuController();
        }
        return instance;
    }


    public void sceneSwitcher(ActionEvent event) throws IOException {
        Button button = (Button)event.getSource();
        if(button.getText().equals("Next") || button.getText().equals("NEW GAME")){
            currentScene++;
        }
        else if(button.getText().equals("Back")) currentScene--;
        switchToScene(event, scenes[currentScene]);
    }

    //METHODS TO SWITCH TO ANOTHER SCENE
    public void switchToScene(ActionEvent event, String fxmlFile) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/it/polimi/galaxytrucker/fxml/"+fxmlFile));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


    //SETTER AND GETTER
    public static LobbyInfo getLobbyInfo() {
        return lobbyInfo;
    }

    public static void setLobbyInfo(LobbyInfo lobbyInfo) {
        GUIMainMenuController.lobbyInfo = lobbyInfo;
    }


}
