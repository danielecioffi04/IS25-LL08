package it.polimi.galaxytrucker.client.gui.menu;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;



public class JoinOptionMenuController {
    @FXML
    private Button myButtonNext;

    private Stage stage;
    private Scene scene;
    private Parent root;
    private String color = "";
    private String username = "";


    public void sceneSwitcher(ActionEvent event) throws IOException {
        Button button = (Button)event.getSource();
        if(button.getText().equals("Next")){
            switchToScene(event, "Loading.fxml");
        }
        else if(button.getText().equals("Back")){
            switchToScene(event, "StartGame.fxml");
        }
    }

    public void switchToScene(ActionEvent event, String fxmlFile) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/fxml/menu/"+fxmlFile));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void setUsername(ActionEvent event) throws IOException{
        TextField textField = (TextField) event.getSource();
        username = textField.getText();
        checkSelections ();
    }

    //set Color
    public void setColorChoice(ActionEvent event)throws IOException{
        RadioButton rButton = (RadioButton) event.getSource();
        color = rButton.getText();
        checkSelections ();
    }

    public void checkSelections (){
        if ((!(color.isEmpty())) && (!(username.isEmpty()))){
            myButtonNext.setDisable(false);
        }
        else{
            myButtonNext.setDisable(true);
        }
    }
}

