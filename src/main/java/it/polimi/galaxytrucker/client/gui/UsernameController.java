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

public class UsernameController {
    private GUIMainMenuController mainMenuController = GUIMainMenuController.getInstance();
    private String username = "";

    @FXML
    private Button myButtonNext;


    //SET the username
    public void setUsername(ActionEvent event) throws IOException{
        TextField textField = (TextField) event.getSource();
        this.username = textField.getText();
        mainMenuController.getLobbyInfo().setUsername(this.username);
        myButtonNext.setDisable(false);
    }

    //GET username
    public String getUsername (){
        return this.username;
    }

    //next: Username to Color
    public void nextUsername (ActionEvent event) throws IOException {
        mainMenuController.sceneSwitcher(event);
    }

    //back : Username to FlightMode
    public void backUsername (ActionEvent event) throws IOException{
        mainMenuController.sceneSwitcher(event);
    }
}
