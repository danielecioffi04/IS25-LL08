package it.polimi.galaxytrucker.GUI.menu;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.GUI.gameBoard.GameBoardController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.LobbyReadyMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.JoinGameRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.JoinGameResponse;
import it.polimi.galaxytrucker.Network.Responses.Utils.JoinGameResponseCause;
import it.polimi.galaxytrucker.Utils.ColorParser;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;



public class JoinOptionMenuController extends GUIController {
    @FXML
    private Button myButtonNext;

    @FXML
    private Label errorLabel;

    private Stage stage;
    private Scene scene;
    private Parent root;
    private String color = "";
    private String username = "";


    public void sceneSwitcher(ActionEvent event) throws IOException {
        Button button = (Button)event.getSource();
        if(button.getText().equals("Next")){
            Client client = getClient();
            JoinGameResponse response = (JoinGameResponse) client.sendRequest(new JoinGameRequest(username, ColorParser.parseString(color)));
            if(response.isOk() && !response.isCanSkipLoading()) switchToScene(event, "Loading.fxml");
            else if(response.isOk() && response.isCanSkipLoading()) switchToGame();
            else displayError(response);
        }
        else if(button.getText().equals("Back")){
            switchToScene(event, "StartGame.fxml");
        }
    }

    public void switchToScene(ActionEvent event, String fxmlFile) throws IOException {
        getClient().removeMessageListener(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/menu/"+fxmlFile));

        root = loader.load();
        GUIController controller = loader.getController();
        controller.setClient(getClient());

        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void switchToGame() throws IOException {
        getClient().removeMessageListener(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/gameBoard/GameBoard.fxml"));

        root = loader.load();
        GUIController controller = loader.getController();
        controller.setClient(getClient());
        ((GameBoardController) controller).postInitialize();

        try {
            stage = (Stage) myButtonNext.getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (NullPointerException e) {

        }
    }

    public void displayError(JoinGameResponse response){
        errorLabel.setOpacity(1);

        switch (response.getCause()){
            case JoinGameResponseCause.FULL -> errorLabel.setText("Error: lobby is full!");
            case JoinGameResponseCause.COLOR_TAKEN -> errorLabel.setText("Error: Color is already taken!");
            case JoinGameResponseCause.USERNAME_AND_COLOR_TAKEN -> errorLabel.setText("Error: username and color already taken");
            case JoinGameResponseCause.NO_LOBBY -> errorLabel.setText("Error: there is no lobby to join!");
            case JoinGameResponseCause.USERNAME_TAKEN -> errorLabel.setText("Error: username taken");
        }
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

    @Override
    public void onMessageReceived(Message message) {
        if(message instanceof LobbyReadyMessage){
            Platform.runLater(()->{
                try {
                    switchToGame();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof DisconnectedMessage){
            Platform.runLater(()->{
                try {
                    handleDisconnection(root, (Stage) myButtonNext.getScene().getWindow(), scene);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }
}

