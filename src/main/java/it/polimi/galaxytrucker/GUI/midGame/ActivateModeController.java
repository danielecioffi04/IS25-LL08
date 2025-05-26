package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.GUI.finalScores.FinalScoresController;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.EffectEndedMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.MidGameEndedMessage;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.*;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.GetMatchTypeRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.*;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.GetMatchTypeResponse;
import it.polimi.galaxytrucker.Utils.DegreeConverter;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;

public class ActivateModeController extends GUIController {
    @FXML
    private GridPane myGridPane1;
    @FXML
    private Group myGroupBobby;
    @FXML
    private Label myLabelModeDescription;
    @FXML
    private ImageView myImageDrawnCard;
    @FXML
    private ImageView myImageDashBoard;

    private String mode;
    private Stage stage;
    private Scene scene;
    private Parent root;

    /**
     * Sets the current mode for the application. The mode determines the behavior
     * of certain components and interactions within the application.
     *
     * @param mode the mode to set, which specifies how the application or its components
     *             behave. Expected values are specific strings describing the desired mode.
     */
    public void setMode(String mode) {
        this.mode = mode;
    }


    /**
     * Initializes the state and position of the group object for the game's UI elements.
     * This method resets the translation coordinates of myGroupBobby to their initial positions
     * and invokes an animation on the group to provide a transition effect.
     */
    public void initialize() {
        myGroupBobby.setTranslateX(0);
        myGroupBobby.setTranslateY(0);
        animationMoves(myGroupBobby);
    }

    /**
     * Performs post-initialization tasks for the ActivateModeController.
     * This method configures the user interface and game elements
     * after the initial setup, ensuring all resources are properly loaded
     * and event handlers are set.
     *
     * @throws IOException if an error occurs while loading resources or initializing elements.
     *
     * Responsibilities:
     * 1. Configures the game board image based on the match type.
     * 2. Populates the grid pane with the tiles received from the server for display.
     * 3. Sets appropriate click event handlers for each image tile in the grid.
     * 4. Retrieves and sets the current card image for the game.
     */
    public void postInitialize() throws IOException {
        setBoardImage();
        populateGridPane();
        setImageViewHandlers();
        retrieveCurrentCard();
    }


    /**
     * Sets the background image for the game board based on the match type.
     * This method retrieves the current match type from the server and assigns
     * an appropriate image to the game board. If the match type is "LEARNING",
     * a specific image is set; otherwise, a different image is used.
     *
     * @throws IOException if there is an error while sending or receiving
     *         the match type request or loading the image resources.
     */
    private void setBoardImage() throws IOException {
        GetMatchTypeResponse getMatchTypeResponse = (GetMatchTypeResponse) getClient().sendRequest(new GetMatchTypeRequest());
        if(getMatchTypeResponse.getMatchType() == MatchType.LEARNING){
            Image image = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/cardboard-1.jpg"));
            myImageDashBoard.setImage(image);
        }
        else{
            Image image = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/cardboard-1b.jpg"));
            myImageDashBoard.setImage(image);
        }
    }

    /**
     * Retrieves the current card image from the server and updates the relevant UI component.
     *
     * This method sends a request to the server to get the current card information
     * using the {@code GetCurrentCardRequest}. If a response containing a card image
     * is received, the method logs the image name and updates the UI to display the card.
     * The card image is set by invoking the {@code setCurrentCard} method.
     *
     * @throws IOException if an error occurs while sending the request or receiving*/
    private void retrieveCurrentCard() throws IOException {
        GetCurrentCardResponse getCurrentCardResponse = (GetCurrentCardResponse) getClient().sendRequest(new GetCurrentCardRequest());
        System.out.println("Current card: "+getCurrentCardResponse.getImage());
        if(getCurrentCardResponse.getImage() != null){
            setCurrentCard(getCurrentCardResponse.getImage());
        }
    }

    /**
     * Sets the image of the current card in the user interface based on the provided image name.
     * This method retrieves the image file located in the "Images/Cards" directory, constructs the
     * file path dynamically using the specified image name, and updates the relevant UI component
     * with the corresponding image.
     *
     * @param imageName the name of the image file (excluding extension) to be displayed as the
     *                  current card. This must not be null. If null, the method does not perform
     *                  any action.
     */
    public void setCurrentCard(String imageName){
        if(imageName != null){
            URL imageUrl = getClass().getResource("/Images/Cards/"+imageName+ ".jpg");
            Image image = new Image(imageUrl.toExternalForm());
            myImageDrawnCard.setImage(image);
        }
    }

    public void setImageViewHandlers(){
        // Add handler in base of the mode
        // Aggiunge un handler di click a tutte le ImageView nella GridPane in base alla mode settata
        System.out.println(mode);
        for (Node node : myGridPane1.getChildren()) {
            if (node instanceof ImageView) {
                if(mode.equals("Cannons")){
                    node.setOnMouseClicked(this::activateCannon);
                    myLabelModeDescription.setText("Hey trucker, it's time. \nActivate the ship's cannons. Let the others see what your firepower can do.");
                    myLabelModeDescription.setWrapText(true);
                }
                else if(mode.equals("Engines")){
                    node.setOnMouseClicked(this::activateEngine);
                    myLabelModeDescription.setText("Hey trucker, it's time. \nActivate the ship's engines and be prepared for liftoff.");
                    myLabelModeDescription.setWrapText(true);
                }
                else{
                    node.setOnMouseClicked(this::activateCannonOrEngine);
                    myLabelModeDescription.setText("Hey trucker, it's time. \nActivate the ship's cannons and engines. Let the others see what your ship can do.");
                    myLabelModeDescription.setWrapText(true);
                }
            }
        }
    }

    /**
     * Activates the cannon for the specified UI tile based on mouse interaction.
     **/
    public void activateCannon(MouseEvent event) {
        ImageView target = (ImageView) event.getSource();
        int row = GridPane.getRowIndex(target);
        int col = GridPane.getColumnIndex(target);
        ActivateDoubleCannonResponse activateDoubleCannonResponse = null;
        try {
            activateDoubleCannonResponse = (ActivateDoubleCannonResponse) getClient().sendRequest(new ActivateDoubleCannonRequest(row+5, col+4));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Cannon activation: "+activateDoubleCannonResponse);

        if(activateDoubleCannonResponse.isOk()){
            target.setDisable(true);
            target.setOpacity(0.5);
        }

    }


    /**
     * Activates the engine for the selected grid tile when a mouse click event occurs.
     * Sends a request to the server to activate the corresponding engine and updates
     * the UI to reflect the activation status.
     *
     * @param event the MouseEvent triggered by clicking on a grid tile.
     *              It provides context about the source of the click and its position.
     */
    public void activateEngine(MouseEvent event) {
        ImageView target = (ImageView) event.getSource();
        int row = GridPane.getRowIndex(target);
        int col = GridPane.getColumnIndex(target);
        ActivateDoubleEngineResponse activateDoubleEngineResponse = null;
        try {
            activateDoubleEngineResponse = (ActivateDoubleEngineResponse) getClient().sendRequest(new ActivateDoubleEngineRequest(row+5, col+4));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if(activateDoubleEngineResponse.isOk()){
            target.setDisable(true);
            target.setOpacity(0.5);
        }

    }

    /**
     * Handles the activation of either a cannon or an engine based on user interaction with the UI.
     * This method determines the grid position of the clicked tile and sends the appropriate activation request
     * to the server. If the activation is successful, the corresponding UI element is disabled.
     *
     * @param event the MouseEvent triggered by clicking on a grid tile. Contains details of the source
     */
    public void activateCannonOrEngine(MouseEvent event) {
        ImageView target = (ImageView) event.getSource();
        int row = GridPane.getRowIndex(target);
        int col = GridPane.getColumnIndex(target);
        ActivateDoubleEngineResponse activateDoubleEngineResponse = null;
        try {
            activateDoubleEngineResponse = (ActivateDoubleEngineResponse) getClient().sendRequest(new ActivateDoubleEngineRequest(row+5, col+4));
        } catch (IOException e) {
            //e.printStackTrace();
        }

        if(activateDoubleEngineResponse.isOk()){
            target.setDisable(true);
            target.setOpacity(0.5);
        }
        else{
            ActivateDoubleCannonResponse activateDoubleCannonResponse = null;
            try {
                activateDoubleCannonResponse = (ActivateDoubleCannonResponse) getClient().sendRequest(new ActivateDoubleCannonRequest(row+5, col+4));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            if(activateDoubleCannonResponse.isOk()){
                target.setDisable(true);
                target.setOpacity(0.5);
            }
        }
    }


    /**
     * Populates the grid pane with tile images received from the server.
     *
     * This method retrieves the board state from the server using a {@code GetBoardRequest}
     * and dynamically places tiles within the grid pane based on their positions on the board.

     * @throws IOException if there is an error during communication with the server
     *                     or while loading resources for the tile images.
     */
    public void populateGridPane() throws IOException {
        Client client = getClient();
        GetBoardResponse response = (GetBoardResponse) client.sendRequest(new GetBoardRequest());

        for (int row = 5; row < 10;  row++){
            for (int col = 4; col < 11;  col++){
                if(response.getTiles()[row][col] != null){
                    Image image = new Image(getClass().getResourceAsStream(response.getTiles()[row][col].getImage() + ".jpg"));
                    ImageView imageView = new ImageView(image);
                    imageView.setFitWidth(95);
                    imageView.setFitHeight(95);
                    imageView.setRotate(DegreeConverter.invert(response.getTiles()[row][col].getRotation()));
                    myGridPane1.add(imageView,(col-4),(row-5));
                }
            }
        }
    }

    /**
     * Handles the event triggered by the "Next" button click.
     * This method sends a request to the server to end the selection phase, checks the server's response,*/
    public void handleNextButton (ActionEvent event) throws IOException {
        Client client = getClient();
        EndSelectionPhaseResponse response = (EndSelectionPhaseResponse) client.sendRequest(new EndSelectionPhaseRequest());

        if(response.isOk()){
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/midGame/MidGame.fxml"));

            root = loader.load();
            GUIController controller = loader.getController();
            controller.setClient(getClient());
            ((MidGameController) controller).postInitialize();

            stage = (Stage) (myGridPane1.getScene().getWindow());
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }else {
            System.out.println("Can't go back to midGame");
        }
    }


    /**
     * Transitions the current user interface to the final scores screen by loading the corresponding FXML file.
     * This method removes the current object as a message listener from the client, loads the
     * "FinalScores.fxml" file, and initializes the respective controller for the final scores display.
     * Once the FXML content is loaded, it updates the primary stage to show the new scene.

     * @throws IOException if there is an issue loading the FXML resource or initializing the GUI components.
     */
    public void switchToFinalScores() throws IOException {
        getClient().removeMessageListener(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/finalScores/FinalScores.fxml"));

        root = loader.load();
        FinalScoresController controller = loader.getController();
        controller.setClient(getClient());
        controller.postInitialize();

        stage = (Stage) (myImageDrawnCard.getScene().getWindow());
        scene = new Scene(root);
        if(stage != null){
            stage.setScene(scene);
            stage.show();
        }
    }

    /**
     * Animates the movement of a specified group of nodes within the UI.
     *
     * @param group the {@code Node} to be animated. The node is moved along the Y-axis
     *              by a predefined value. It must not be null.
     */
    void animationMoves (Node group) {
        TranslateTransition translate = new TranslateTransition();
        translate.setNode(group);
        translate.setDuration(Duration.millis(1500 ));
        translate.setCycleCount(1);
        translate.setByX(0);
        translate.setByY(-333);
        translate.setAutoReverse(false);
        translate.play();
    }

    @Override
    public void onMessageReceived(Message message) {
        if(message instanceof MidGameEndedMessage){
            Platform.runLater(()->{
                try {
                    switchToFinalScores();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof EffectEndedMessage){
            Platform.runLater(()->{
                System.err.println("Effect ended ma in wrong controller");
            });
        }
    }
}
