package it.polimi.galaxytrucker.GUI.menu;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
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

    /**
     * Switches between different scenes in the application's user interface based on the type of action
     * event triggered by a button and its label text ("Next" or "Back"). When the "Next" button is clicked,
     * it sends a request to create a new game and, based on the response, either switches to the "Loading" scene
     * or displays an error message. When the "Back" button is clicked, the method navigates back to the start game scene.
     *
     * @param event the action event triggered by the user, associated with a button click, which determines the scene switch logic.
     * @throws IOException if an error occurs during scene loading or network communication.
     * @throws ClassNotFoundException if the response object from the server cannot be deserialized.
     */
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


    /**
     * Switches the user interface to a new scene based on the provided FXML file.
     * This method ensures proper setup of the new scene's controller and reassigns the stage's scene.
     *
     * @param event the ActionEvent triggered by the user's interaction, such as a button click
     * @param fxmlFile the name of the FXML file to load, located in the /fxml/menu/ directory
     * @throws IOException if an error occurs while loading the FXML file
     */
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


    /**
     * Sets the number of players based on the selected radio button associated with the triggered action event.
     * Parses the text of the selected radio button to determine the player count,
     * updates the number of players in the lobby information, and verifies the current selections.
     *
     * @param event the action event triggered by a radio button click, used to determine the selected number of players
     * @throws IOException if an error occurs during input or output operations
     */
    public void setNumberOfPlayers(ActionEvent event) throws IOException{
        RadioButton rButton = (RadioButton) event.getSource();
        String text = rButton.getText();
        players = Integer.parseInt(text);
        lobbyInfo.setPlayers(players);
        checkSelections ();
    }


    /**
     * Handles the selection of flight mode based on the button clicked by the user.
     * Updates the flight mode in the lobby information and visually indicates the selected button.
     * Resets the styles of other flight mode buttons and checks the current selections.
     *
     * @param event the action event triggered by a button click, used to determine and update the selected flight mode
     * @throws IOException if an error occurs during input or output operations
     */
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

    /**
     * Resets the style of the specified button by removing the "button-with-yellow-border" CSS class
     * from its style class list.
     *
     * @param button the Button whose style is to be reset
     */
    public void resetButtonStyle(Button button){
        button.getStyleClass().remove("button-with-yellow-border");
    }


    /**
     * Sets the username based on the text entered in the source TextField of the triggered ActionEvent.
     * Updates the username field, assigns it to the LobbyInfo object, and verifies current selections.
     *
     * @param event the ActionEvent triggered by the user
     * @throws IOException if an error occurs during input or output operations
     */
    public void setUsername(ActionEvent event) throws IOException{
        TextField textField = (TextField) event.getSource();
        username = textField.getText();
        lobbyInfo.setUsername(username);
        checkSelections ();
    }


    /**
     * Sets the color choice based on the radio button selected during the action event.
     * Updates the selected color, stores the choice in the lobby information,
     * and verifies all selections in the current state of the application.
     *
     * @param event the ActionEvent triggered by the user's interaction with a radio button,
     *              used to determine and update the selected color choice.
     * @throws IOException if an error occurs during input or output operations.
     */
    public void setColorChoice(ActionEvent event)throws IOException{
        RadioButton rButton = (RadioButton) event.getSource();
        color = rButton.getText();
        lobbyInfo.setColorChoice(color);
        checkSelections ();
    }


    /**
     * Validates the current state of user selections in the application's option menu.
     * Determines whether all necessary fields (players, flightMode, color, and username)
     * have valid values and enables or disables the "Next" button accordingly.
     *
     * The "Next" button (myButtonNext) is enabled if:
     * - The number of players is greater than 0.
     * - A flight mode selection is made.
     * - A color selection is made.
     * - A username is provided.
     *
     * If any of these conditions are not met, the "Next" button is disabled.
     */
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
