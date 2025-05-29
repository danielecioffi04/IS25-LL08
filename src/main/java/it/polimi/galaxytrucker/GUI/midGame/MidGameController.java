package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.GUI.finalScores.FinalScoresController;
import it.polimi.galaxytrucker.Model.Enums.Direction;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.*;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.*;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.GetMatchTypeRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.*;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.GetMatchTypeResponse;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Utils.DegreeConverter;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Optional;

public class MidGameController extends GUIController {
    @FXML
    private GridPane myGridPane1;
    @FXML
    private AnchorPane myAnchorPaneInfobox;
    @FXML
    private Label myLabelinfo;
    @FXML
    private ImageView myImageDrawnCard;
    @FXML
    private VBox myLeaderButtonsVBox;
    @FXML
    private ImageView myImageDashBoard;
    @FXML
    private ImageView myImageCardboard;
    @FXML
    private Label myDiceResultLabel;
    @FXML
    private Button myButtonApplyEffect;
    @FXML
    private Button myButtonShootMetheor;
    @FXML
    private Button myButtonDrawCard;
    @FXML
    private ImageView myImageDice1;
    @FXML
    private ImageView myImageDice2;
    @FXML
    private Group myDiceResultGroup;
    @FXML
    private ImageView myImageSeeOthersShip;


    private MatchType matchType;

    private Stage stage;
    private Scene scene;
    private Parent root;

    public void initialize() {
        myAnchorPaneInfobox.setVisible(false);
    }

    /**
     * Performs the necessary operations to initialize and set up the mid-game UI components
     * and functionalities. This method is intended to be called after the main game page
     * (MidGame.fxml) is loaded.
     *
     * @throws IOException If an error occurs during network communication or resource handling.
     *
     * The method performs the following actions:
     * - Sets up the board image and cardboard view based on the match type.
     * - Populates the grid pane to display the player's ship layout.
     * - Configures the event handler to hide the information box when the user clicks outside
     *   the grid pane.
     * - Disables leader-specific buttons if the player is not the game leader.
     * - Retrieves the current card to update its display if applicable.
     */
    public void postInitialize() throws IOException {
        setBoardImageAndCardboardView();
        populateGridPane();
        setupOutsideClickHandler();     // HANDLER FOR REMOVING INFOBOX WHEN CLICKED OUTSIDE THE GRIDPANE
        disableUnavailableButtons();    // Checks if player is leader and disables buttons
        retrieveCurrentCard();
    }


    /**
     * Configures and sets the images for the game board and cardboard view based on the current match type.
     * This method determines the match type by sending a request to the server and updates the UI accordingly.
     *
     * If the match type is determined as {@code MatchType.LEARNING}, the following actions are performed:
     * - The background image of the main game board is set to "cardboard-1.jpg".
     * - The image of the cardboard panel is set to "cardboard-3.png".
     *
     * If the match type is not {@code MatchType.LEARNING}, the match type is set to {@code MatchType.LEVEL_TWO}.
     *
     * This method throws a {@code RuntimeException} if an {@code IOException} occurs during
     */
    public void setBoardImageAndCardboardView() {
        GetMatchTypeResponse getMatchTypeResponse = null;
        try {
            getMatchTypeResponse = (GetMatchTypeResponse) getClient().sendRequest(new GetMatchTypeRequest());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if(getMatchTypeResponse.getMatchType() == MatchType.LEARNING){
            matchType = MatchType.LEARNING;
            Image image = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/cardboard-1.jpg"));
            myImageDashBoard.setImage(image);
            myImageSeeOthersShip.setImage(image);

            Image image2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/cardboard-3.png"));
            myImageCardboard.setImage(image2);
        }
        else matchType = MatchType.LEVEL_TWO;
    }

    /**
     * Populates the grid pane with visual elements representing the game board's tiles.
     * This method retrieves the board information from the server and dynamically updates
     * the grid pane based on the received data.
     *
     * @throws IOException If an error occurs during communication with the server or while loading resources.
     */
    public void populateGridPane() throws IOException {
        Client client = getClient();
        GetBoardResponse response = (GetBoardResponse) client.sendRequest(new GetBoardRequest());
        myGridPane1.getChildren().clear();

        for (int row = 5; row < 10;  row++){
            for (int col = 4; col < 11;  col++){
                if(response.getTiles()[row][col] != null){
                    Image image = new Image(getClass().getResourceAsStream(response.getTiles()[row][col].getImage() + ".jpg"));
                    ImageView imageView = new ImageView(image);
                    imageView.setFitWidth(100);
                    imageView.setFitHeight(100);
                    imageView.setRotate(DegreeConverter.invert(response.getTiles()[row][col].getRotation()));
                    myGridPane1.add(imageView,(col-4),(row-5));
                }
            }
        }

        setupImageClickHandlers();
    }

    /**
     * Configures click event handlers for all {@code ImageView} components contained within
     * the {@code myGridPane1}, enabling interaction with the images displayed in the grid pane.
     *
     * This setup allows users to interact with the {@code ImageView} components by clicking
     * on them, triggering the corresponding click-handling logic defined in the
     * {@code handleImageClick} method.
     */
    private void setupImageClickHandlers() {
        for (Node node : myGridPane1.getChildren()) {
            if (node instanceof ImageView) {
                node.setOnMouseClicked(this::handleImageClick);
            }
        }
    }

    /**
     * Handles the click event on an image within the grid pane. This method is triggered
     * when a user clicks on an {@code ImageView} component, retrieves the position of the
     * clicked image in the grid pane, and displays an information box associated with that tile.
     *
     * The method performs the following tasks:
     * - Identifies the clicked image and its position within the grid pane.
     * - Computes the appropriate position to display the information box relative to the clicked image.
     * - Updates and displays the information box with details associated with the specified tile.
     * - Propagates any {@code IOException} that occurs during information retrieval.
     *
     * @param event the {@code MouseEvent} that triggered this method, containing details
     *              about the click event, such as the source of the click.
     */
    private void handleImageClick(MouseEvent event) {
        ImageView clickedImage = (ImageView) event.getSource();
        int col = GridPane.getColumnIndex(clickedImage);
        int row = GridPane.getRowIndex(clickedImage);

        final double OFFSET_X = 70;
        final double OFFSET_Y = 50;

        Bounds boundsInScene = clickedImage.localToScene(clickedImage.getBoundsInLocal());
        Point2D parentCoords = myAnchorPaneInfobox.getParent().sceneToLocal(
                boundsInScene.getMinX(), boundsInScene.getMinY());

        myAnchorPaneInfobox.setLayoutX(parentCoords.getX() + OFFSET_X);
        myAnchorPaneInfobox.setLayoutY(parentCoords.getY() + OFFSET_Y);

        myAnchorPaneInfobox.setVisible(true);
        try {
            updateInfoboxContent(row, col);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Updates the content of the information box with details about a specific tile based on its row
     * and column indices. This method sends a request to the server to retrieve information about the
     * specified tile and updates the UI components accordingly. If no information is found for the
     * specified tile, a default message is displayed.
     *
     * @param row the row index of the tile whose information is being retrieved
     * @param col the column index of the tile whose information is being retrieved
     * @throws IOException if an error occurs during the communication with the server
     */
    private void updateInfoboxContent(int row,int col) throws IOException {
        GetTileInfosResponse getTileInfosResponse = (GetTileInfosResponse) getClient().sendRequest(new GetTileInfosRequest(row+5, col+4));

        if(getTileInfosResponse.getTitle() == null) myLabelinfo.setText("No infos on this tile");
        else myLabelinfo.setText(getTileInfosResponse.getTitle()+"\n"+getTileInfosResponse.getBody());
    }

    /**
     * Sets up an event handler to hide the information box when the user clicks
     * outside of the specified grid pane or anchor pane. This method leverages
     * a mouse event filter to detect clicks on elements outside the designated
     * UI components and modifies the visibility of the information box accordingly.
     *
     */
    private void setupOutsideClickHandler() {
        Platform.runLater(() -> {
            myGridPane1.getScene().addEventFilter(MouseEvent.MOUSE_PRESSED, event -> {
                Node target = (Node) event.getTarget();
                if (!isDescendant(myGridPane1, target) && !isDescendant(myAnchorPaneInfobox, target)) {
                    myAnchorPaneInfobox.setVisible(false);
                }
            });
        });
    }

    /**
     * Checks whether a given node is a descendant of another node in the scene graph hierarchy.
     * This method traverses up the parent chain of the target node and compares
     * each parent with the specified parent node.
     *
     * @param parent the node to check against as the potential ancestor
     * @param target the node to be verified as a descendant of the parent
     * @return true if the target is a descendant of the parent, false otherwise
     */
    private boolean isDescendant(Node parent, Node target) {
        Node current = target;
        while (current != null) {
            if (current == parent) return true;
            current = current.getParent();
        }
        return false;
    }


    /**
     * Disables or enables leader-specific UI buttons based on the user's leadership status.
     *
     * This method sends a {@code LeaderRequest} to the server to determine whether
     * the current user is the leader. If the user is not a leader, the leader-specific
     * buttons are hidden by setting the visibility of the {@code myLeaderButtonsVBox}
     * to {@code false}. If the user is the leader, the buttons are made visible
     * by setting the visibility to {@code true}.
     *
     * @throws IOException if an error occurs during communication with the server
     *                     while sending the request or receiving the response.
     */
    private void disableUnavailableButtons() throws IOException {
        LeaderResponse leaderResponse = (LeaderResponse) getClient().sendRequest(new LeaderRequest());

        if(!leaderResponse.isLeader()) myLeaderButtonsVBox.setVisible(false);
        else{
            IsEffectEndedResponse effectEndedResponse = (IsEffectEndedResponse) getClient().sendRequest(new IsEffectEndedRequest());
            if(effectEndedResponse.isEnded()){
                myButtonApplyEffect.setDisable(true);
                myButtonDrawCard.setDisable(false);
            }
            else{
                myButtonDrawCard.setDisable(true);
            }

            IsAsteroidPhaseStartedResponse shootingStartedResponse = (IsAsteroidPhaseStartedResponse) getClient().sendRequest(new IsAsteroidPhaseStartedRequest());
            if(shootingStartedResponse.isStarted()){
                myButtonShootMetheor.setVisible(true);
            }

            myLeaderButtonsVBox.setVisible(true);
        }
    }


    /**
     * Switches the current view to the "Activate Mode" interface. This method loads the
     * ActivateMode.fxml file, initializes the associated controller, and sets up the stage
     * with the new scene.
     *
     * @param mode the specific mode to set within the ActivateModeController.
     * @throws IOException if there is an error during the loading of the FXML resource.
     */
    public void switchToActivateMode(String mode) throws IOException {
        getClient().removeMessageListener(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/midGame/ActivateMode.fxml"));

        root = loader.load();
        GUIController controller = loader.getController();
        controller.setClient(getClient());
        ((ActivateModeController) controller).setMode(mode);
        ((ActivateModeController) controller).postInitialize();

        stage = (Stage) (myImageDrawnCard.getScene().getWindow());
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Switches the current game view to the "Final Scores" screen.
     *
     * This method performs the following operations:
     * 1. Removes the message listener associated with the current controller.
     * 2. Loads the "Final Scores" FXML layout from the specified resource.
     * 3. Initializes the corresponding controller for the "Final Scores" screen.
     * 4. Passes the client instance to the newly created controller and invokes its post-initialization method.
     * 5. Updates the stage with the new scene for the "Final Scores" interface and makes it visible.
     *
     * @throws IOException If an error occurs while loading the FXML file or setting up the scene.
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
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Handles the action of drawing a card when the associated button is clicked.
     */
    public void drawCardOnClick(ActionEvent event) {
        DrawCardResponse drawCardResponse = null;
        try {
            drawCardResponse = (DrawCardResponse) getClient().sendRequest(new DrawCardRequest());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        myImageDrawnCard.setTranslateX(0);
        myImageDrawnCard.setTranslateY(0);

        animationMoves(myImageDrawnCard);
        setCurrentCard(drawCardResponse.getImage());
        myButtonApplyEffect.setDisable(false);
        myButtonDrawCard.setDisable(true);


    }

    /**
     * Animates the movement of a given Node using a translation transition.
     *
     * @param image the Node to be animated
     */
    void animationMoves (Node image) {
        TranslateTransition translate = new TranslateTransition();
        translate.setNode(image);
        translate.setDuration(Duration.millis(1500 ));
        translate.setCycleCount(1);
        translate.setByX(280);
        translate.setByY(0);
        translate.setAutoReverse(false);
        translate.play();
    }

    /**
     * Sets the current card image based on the provided image name. This method retrieves the
     * image resource specified by the image name and updates the image view to display the card.
     *
     * @param imageName the name of the image file representing the card (without extension)
     *                  to be displayed. If null, the method does nothing.
     */
    public void setCurrentCard(String imageName){
        if(imageName != null){
            URL imageUrl = getClass().getResource("/Images/Cards/"+imageName+ ".jpg");
            Image image = new Image(imageUrl.toExternalForm());
            myImageDrawnCard.setImage(image);
        }
    }

    /**
     * Retrieves the current card from the server and updates the UI components accordingly.
     *
     * This method sends a {@code GetCurrentCardRequest} to the server to obtain the current card's image.
     * It performs the following tasks:
     *
     * - Sends a request to the server to retrieve the current card information.
     * - Displays the image of the current card in the relevant UI component, if available.
     * - Animates the movement of the card display element if a card is successfully retrieved.
     * - Disables the draw card button if a card is retrieved; otherwise, keeps it enabled.
     *
     * @throws IOException If an error occurs during network communication.
     */
    public void retrieveCurrentCard() throws IOException {
        GetCurrentCardResponse getCurrentCardResponse = (GetCurrentCardResponse) getClient().sendRequest(new GetCurrentCardRequest());
        if(getCurrentCardResponse.getImage() != null){
            myImageDrawnCard.setTranslateX(0);
            myImageDrawnCard.setTranslateY(0);

            animationMoves(myImageDrawnCard);
            setCurrentCard(getCurrentCardResponse.getImage());
            myButtonDrawCard.setDisable(true);
        }
        else{
            myButtonDrawCard.setDisable(false);
        }
    }

    /**
     * Applies an effect when the associated button is clicked.
     * Sends a request to the server to apply an effect related to the current game state
     * and prints the response status.
     *
     * @param event the {@code ActionEvent} that triggered this method, typically corresponding
     *              to the button click action.
     * @throws IOException if an error occurs during the sending or receiving of the server request.
     */
    public void applyEffectOnClick(ActionEvent event) throws IOException {
        ApplyEffectResponse applyEffectRequest = (ApplyEffectResponse) getClient().sendRequest(new ApplyEffectRequest(myImageDrawnCard.getImage().getUrl()));
    }

    /**
     * Triggers the shooting of a meteor when a user action (e.g., button click) occurs.
     *
     * @param event The ActionEvent triggered by the user interaction.
     * @throws IOException If an I/O error occurs while processing the shooting request.
     */
    public void shootMeteorOnClick(ActionEvent event) throws IOException {
        getClient().sendRequest(new ShootAsteroidRequest());
    }

    /**
     * Opens a popup window depending on the match type. The popup displays the appropriate
     * UI and initializes its controller based on the MatchType enum.
     *
     * @param event the mouse event that triggered the popup, required to handle any user interaction context.
     */
    public void openPopup(MouseEvent event) {
        try {
            FXMLLoader fxmlLoader = null;

            if(matchType == MatchType.LEARNING) fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/CardboardLearning.fxml"));
            else fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/CardboardLevel2.fxml"));
            Parent popupRoot = fxmlLoader.load();

            CardboardLevel2Controller cardboardLevel2Controller;
            LearningCardBoardController learningCardBoardController;
            if(matchType == MatchType.LEVEL_TWO){
                cardboardLevel2Controller = fxmlLoader.getController();
                cardboardLevel2Controller.setClient(getClient());
                cardboardLevel2Controller.postInitialize();
            }
            else{
                learningCardBoardController = fxmlLoader.getController();
                learningCardBoardController.setClient(getClient());
                learningCardBoardController.postInitialize();
            }

            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setScene(new Scene(popupRoot));
            popupStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Displays a modal popup window to accept a reward during a mid-game scenario.
     * This method loads the FXML resource for the reward popup and initializes
     * its controller with the necessary client and stage information.
     * The popup is shown in a blocking manner, requiring user input to proceed
     * (e.g., clicking on Yes or No buttons to close the popup).
     *
     * The window close button ("X") is disabled to ensure the user must explicitly
     * interact with the provided buttons to continue.
     *
     * Handles exceptions that may occur during the loading of the FXML file or
     * interaction with the popup window.
     */
    public void acceptRewardPopup() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/PopupAcceptReward.fxml"));
            Parent popupRoot = fxmlLoader.load();

            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setResizable(false);
            popupStage.setScene(new Scene(popupRoot));

            // Disable close window with the "X"
            popupStage.setOnCloseRequest(event -> {
                event.consume(); // don't close until I click on Yes or No Button
            });

            // get popup controller in order to get acces to the buttons
            PopupAcceptRewardController controller = fxmlLoader.getController();
            controller.setClient(getClient());
            controller.setStage(popupStage); // Pass the stage to controller

            popupStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Displays a popup window that allows the user to choose a planet.
     * The popup is modal and disables closing the window with the "X" button.
     *
     * @param list An ArrayList of Integer objects representing the list of planets available to choose from.
     */
    public void choosePlanetPopup(ArrayList<Integer> list) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/PopupChoosePlanet.fxml"));
            Parent popupRoot = fxmlLoader.load();

            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setResizable(false);
            popupStage.setScene(new Scene(popupRoot));

            // Disable close window with the "X"
            popupStage.setOnCloseRequest(event -> {
                event.consume();
            });

            PopupChoosePlanetController controller = fxmlLoader.getController();
            controller.setClient(getClient());
            ((PopupChoosePlanetController) controller).setListNumberOfPlanets(list);
            controller.setStage(popupStage);

            popupStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Displays a modal popup dialog to use a shield during the mid-game phase.
     *
     * This method loads a predefined FXML layout for the "use shield" popup, initializes its controller,
     * and shows the dialog as a modal window. The dialog prevents interaction with other application
     * windows until it is closed. The popup contains functionality to ensure it cannot be closed
     * directly via the close button without interacting with the provided buttons in the popup.
     *
     */
    public void useShieldPopup() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/PopupUseShield.fxml"));
            Parent popupRoot = fxmlLoader.load();

            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setResizable(false);
            popupStage.setScene(new Scene(popupRoot));

            popupStage.setOnCloseRequest(event -> {
                event.consume(); // don't close until I click on Yes or No Button
            });

            // get popup controller in order to get acces to the buttons
            PopupUseShieldController controller = fxmlLoader.getController();
            controller.setClient(getClient());
            controller.setStage(popupStage); // Pass the stage to controller

            popupStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Displays a modal popup window prompting the user to confirm the use of
     * the "Double Cannon" feature during the game.
     *
     * The popup is loaded from a pre-defined FXML file and is configured to be
     * non-resizable and modal, ensuring that the user interacts with this window
     * before returning to the main application. The controller for the popup is
     * initialized and supplied with the required client and stage details.
     *
     * If the popup is closed using the window's close button, the action is
     * consumed to prevent unintentional closing without explicit user input.
     * Any exceptions related to the loading of the FXML resource are caught
     * and printed to the stack trace.
     */
    public void useDoubleCannonPopup() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/PopupUseDoubleCannon.fxml"));
            Parent popupRoot = fxmlLoader.load();

            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setResizable(false);
            popupStage.setScene(new Scene(popupRoot));

            popupStage.setOnCloseRequest(event -> {
                event.consume(); // don't close until I click on Yes or No Button
            });

            // get popup controller in order to get acces to the buttons
            PopupUseDoubleCannonController controller = fxmlLoader.getController();
            controller.setClient(getClient());
            controller.setStage(popupStage); // Pass the stage to controller

            popupStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }












    public void seeOthersShip(MouseEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/PopupOthersShip.fxml"));
            Parent popupRoot = fxmlLoader.load();

            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setResizable(false);
            popupStage.setScene(new Scene(popupRoot));


            OthersShipController othersShipController;
            othersShipController = fxmlLoader.getController();
            othersShipController.setClient(getClient());
            othersShipController.postInitialize();

            popupStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }









    /**
     * Sets the dice result, including the numerical result, direction, and whether the dice result is considered "big."
     * Updates the display label and changes the dice images based on the result value.
     *
     * @param result The numerical result of the dice roll, ranging from 2 to 12.
     * @param direction The direction associated with the dice result.
     * @param big A boolean indicating whether the dice result is considered "big."
     */
    public void setDiceResult(int result, Direction direction, boolean big){
        myDiceResultLabel.setText("Dice result: "+result + " Direction: "+direction + " Big: "+big);
        if (result == 2){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice1.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice1.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 3){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice1.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice2.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 4){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice2.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice2.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 5){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice1.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice4.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 6){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice3.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice3.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 7){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice1.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice6.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 8){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice4.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice4.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 9){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice3.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice6.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 10){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice5.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice5.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 11){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice5.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice6.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 12){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice6.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice6.png"));
            myImageDice2.setImage(imageDice2);
        }
    }







    @Override
    public void onMessageReceived(Message message) {
        if(message instanceof NewCardDrawnMessage){
            // control on the leader: if you are the leader you don't need to update the mission card image, otherwise update the image
            Platform.runLater(()-> {
                Client client = getClient();
                LeaderResponse response_leader = null;
                try {
                    response_leader = (LeaderResponse) client.sendRequest(new LeaderRequest());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

                if(!response_leader.isLeader()){
                    myImageDrawnCard.setTranslateX(0);
                    myImageDrawnCard.setTranslateY(0);

                    animationMoves(myImageDrawnCard);
                    setCurrentCard(((NewCardDrawnMessage) message).getImage());

                }
            });
        }
        if(message instanceof LeaderUpdatedMessage){
            Platform.runLater(()-> {
                try {
                    disableUnavailableButtons();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof ChooseCannonsMessage){
            Platform.runLater(()->{
                try {
                    switchToActivateMode("Cannons");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof ChooseEngineMessage){
            Platform.runLater(()->{
                try {
                    switchToActivateMode("Engines");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof ChooseCannonsAndEnginesMessage){
            Platform.runLater(()->{
                try {
                    switchToActivateMode("CannonsEngines");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof RewardMessage){
            Platform.runLater(()->{
                acceptRewardPopup();
            });
        }
        if(message instanceof ChoosePlanetMessage){
            Platform.runLater(()->{
                choosePlanetPopup(((ChoosePlanetMessage) message).getAvailablePlanets());
            });
        }
        if(message instanceof UseShieldMessage){
            Platform.runLater(()->{
                useShieldPopup();
            });
        }
        if(message instanceof UseDoubleCannonMessage){
            Platform.runLater(()->{
                useDoubleCannonPopup();
            });
        }
        if(message instanceof DiceResultMessage){
            Platform.runLater(()->{
                myDiceResultGroup.setVisible(true);
                setDiceResult(((DiceResultMessage) message).getResult(), ((DiceResultMessage) message).getDirection(), ((DiceResultMessage) message).isBig());
            });
        }
        if(message instanceof ShipChangedMessage){
            Platform.runLater(()->{
                try {
                    populateGridPane();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof MeteorShootingPhaseStartedMessage){
            Platform.runLater(()->{
                myButtonApplyEffect.setDisable(true);
                myButtonShootMetheor.setVisible(true);
                myDiceResultGroup.setVisible(true);
            });
        }
        if(message instanceof MeteorShootingPhaseEndedMessage){
            Platform.runLater(()->{
                myButtonShootMetheor.setVisible(false);
                myDiceResultGroup.setVisible(false);
            });
        }
        if(message instanceof EffectStartedMessage){
            Platform.runLater(()->{
                myButtonApplyEffect.setDisable(false);
            });
        }
        if(message instanceof EffectEndedMessage){
            Platform.runLater(()->{
                myButtonDrawCard.setDisable(false);
                myButtonApplyEffect.setDisable(true);
            });
        }
        if(message instanceof DisconnectedMessage){
            Platform.runLater(()->{
                try {
                    handleDisconnection(root, (Stage) myLabelinfo.getScene().getWindow(), scene);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof MidGameEndedMessage){
            Platform.runLater(()->{
                try {
                    switchToFinalScores();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof DisconnectedMessage){
            Platform.runLater(()->{
                try {
                    handleDisconnection(root, (Stage) myImageDashBoard.getScene().getWindow(), scene);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }
}