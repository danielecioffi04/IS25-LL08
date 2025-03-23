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

public class FlightModeController {
    private GUIMainMenuController mainMenuController = GUIMainMenuController.getInstance();
    private String flightChoice = "";

    @FXML
    private Button myButtonNext;

    //SET flight choice
    public void setFlightChoice(ActionEvent event) throws IOException{
        Button button = (Button) event.getSource();
        this.flightChoice= button.getText();
        mainMenuController.getLobbyInfo().setFlightChoice(this.flightChoice);
        myButtonNext.setDisable(false);
    }

    //GET flight choice
    public String getFlightChoice(){
        return this.flightChoice;
    }

    //next: FlightMode to Username
    public void nextFlightMode (ActionEvent event) throws IOException {
        mainMenuController.sceneSwitcher(event);
    }

}
