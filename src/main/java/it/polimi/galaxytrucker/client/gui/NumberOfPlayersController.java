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
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class NumberOfPlayersController {
    private GUIMainMenuController mainMenuController = GUIMainMenuController.getInstance();
    int players = 0;

    @FXML
    private Button myButtonNext;

    @FXML
    private BorderPane myBorderPaneNumOfPlayers;

    //SET number of players
    public void setNumberOfPlayers(ActionEvent event) throws IOException{
        Button button = (Button) event.getSource();     //get the object that has generated the event
        String text = button.getText();     //text from the button
        this.players = Integer.parseInt(text);
        mainMenuController.getLobbyInfo().setPlayers(this.players);
        myButtonNext.setDisable(false);
    }

    //GET number of players
    public int getNumberOfPlayers(){
        return this.players;
    }

    //next : NumberOfPlayers to FlightMode
    public void nextNumberOfPlayers (ActionEvent event) throws IOException {
        mainMenuController.sceneSwitcher(event);
    }

    //back : NumberOfPlayers to StartGame
    public void backNumberOfPlayers (ActionEvent event) throws IOException{
        mainMenuController.sceneSwitcher(event);
    }
}




