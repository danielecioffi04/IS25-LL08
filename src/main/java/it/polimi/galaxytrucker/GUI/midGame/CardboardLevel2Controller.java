package it.polimi.galaxytrucker.GUI.midGame;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class CardboardLevel2Controller {
    @FXML
    private Button myButtonBack;

    public void closePopup(ActionEvent event) {
        Stage stage = (Stage) myButtonBack.getScene().getWindow();
        stage.close();
    }
}
