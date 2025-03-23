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

public class StartGameController {

    private GUIMainMenuController mainMenuController = GUIMainMenuController.getInstance();

    public void handleNewGame(ActionEvent event) throws IOException {
        mainMenuController.sceneSwitcher(event);
    }
}
