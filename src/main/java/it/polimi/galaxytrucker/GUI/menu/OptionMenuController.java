package it.polimi.galaxytrucker.GUI.menu;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Messages.MessageListener;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.Response;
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


public class OptionMenuController extends GUIController {
    private Stage stage;
    private Scene scene;
    private Parent root;

    private static LobbyInfo lobbyInfo = new LobbyInfo();

    private int players = 0;
    private String flightMode = "";
    private String color = "";
    private String username = "";

    @FXML
    private Button myButtonNext;

    @FXML
    private Button myButtonTestFlight;

    @FXML
    private Button myButtonLevel2Flight;

    @FXML
    private Label errorLabel;

    public void sceneSwitcher(ActionEvent event) throws IOException, ClassNotFoundException {
        Button button = (Button)event.getSource();
        if(button.getText().equals("Next")){
            Client client = getClient();
            CreateGameResponse response = (CreateGameResponse) client.sendRequest(new CreateGameRequest(lobbyInfo));
            if(response.isOk()) switchToScene(event, "Loading.fxml");
            else{
                errorLabel.setText("Error: a match has already been created");
                errorLabel.setOpacity(1);
            }
        }
        else if(button.getText().equals("Back")){
            switchToScene(event, "StartGame.fxml");
        }
    }

    //METHODS TO SWITCH TO ANOTHER SCENE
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

    //set number of players
    public void setNumberOfPlayers(ActionEvent event) throws IOException{
        RadioButton rButton = (RadioButton) event.getSource();
        String text = rButton.getText();
        players = Integer.parseInt(text);
        lobbyInfo.setPlayers(players);
        checkSelections ();
    }

    //set Flight choice
    public void setFlightChoice(ActionEvent event) throws IOException{
        Button button = (Button) event.getSource();
        flightMode = button.getText() ;
        lobbyInfo.setFlightChoice(flightMode);

        resetButtonStyle(myButtonTestFlight);
        resetButtonStyle(myButtonLevel2Flight);

        if(flightMode.equals("Test flight"))
        {
            myButtonTestFlight.getStyleClass().add("button-with-yellow-border");
        }else if (flightMode.equals("Level 2 flight")){
            myButtonLevel2Flight.getStyleClass().add("button-with-yellow-border");
        }

        checkSelections ();
    }

    public void resetButtonStyle(Button button){
        button.getStyleClass().remove("button-with-yellow-border");
    }

    //set Username
    public void setUsername(ActionEvent event) throws IOException{
        TextField textField = (TextField) event.getSource();
        username = textField.getText();
        lobbyInfo.setUsername(username);
        checkSelections ();
    }

    //set Color
    public void setColorChoice(ActionEvent event)throws IOException{
        RadioButton rButton = (RadioButton) event.getSource();
        color = rButton.getText();
        lobbyInfo.setColorChoice(color);
        checkSelections ();
    }

    public void checkSelections (){
        if ((players !=0) && (!(flightMode.isEmpty())) && (!(color.isEmpty())) && (!(username.isEmpty()))){
            myButtonNext.setDisable(false);
        }
        else{
            myButtonNext.setDisable(true);
        }
    }

    @Override
    public void onMessageReceived(Message message) {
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
