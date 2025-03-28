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

public class ColorController {
    private Stage stage;
    private GUIMainMenuController mainMenuController = GUIMainMenuController.getInstance();
    private String colorChoice = "";

    @FXML
    private Button myButtonNext;

    //SET the color
    public void setColorChoice(ActionEvent event)throws IOException{
        Button button = (Button) event.getSource();
        this.colorChoice= button.getText();
        mainMenuController.getLobbyInfo().setColorChoice(this.colorChoice);
        myButtonNext.setDisable(false);
    }

    //GET color
    public String getColorChoice(){
        return this.colorChoice;
    }

    //next: Color to Loading
    public void nextColor (ActionEvent event) throws IOException {
        mainMenuController.sceneSwitcher(event);
    }

    //back : Color to Username
    public void backColor (ActionEvent event) throws IOException{
        mainMenuController.sceneSwitcher(event);
    }
}
