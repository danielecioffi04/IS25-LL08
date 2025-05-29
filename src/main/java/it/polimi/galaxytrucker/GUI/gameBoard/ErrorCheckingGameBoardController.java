package it.polimi.galaxytrucker.GUI.gameBoard;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.GUI.midGame.MidGameController;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.FixErrorsMessages.ErrorPhaseEndedMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.FixErrorsRequests.EndFixingRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.FixErrorsRequests.RemoveTileRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetBoardRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.GetMatchTypeRequest;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.FixErrorsResponses.EndFixingResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.FixErrorsResponses.RemoveTileResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetBoardResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.GetMatchTypeResponse;
import it.polimi.galaxytrucker.Utils.DegreeConverter;
import javafx.application.Platform;
import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Pair;

import java.io.IOException;

public class ErrorCheckingGameBoardController extends GUIController {

    @FXML
    private GridPane myGridPane1;
    @FXML
    private Button myButtonNext;
    @FXML
    private Group myErrorGroup;
    @FXML
    private ImageView myImageDashBoard;
    @FXML
    private Label myLabelNumberOfTiles;
    @FXML
    private StackPane myStackPaneRemovedTiles;

    private Stage stage;
    private Scene scene;
    private Parent root;

    private int numberOfRemovedTiles = 0;

    /**
     * Initializes the game board controller by setting up the tiles within the grid pane
     * to respond to user interaction. This method configures all tiles to be susceptible
     * to destruction through event handling.
     * It delegates the actual setup process to the {@link #setupDestroy()} method,
     * which ensures each ImageView node added to the grid pane is assigned a
     * mouse click event listener.
     */
    public void initialize (){
        setupDestroy();     // SETUP TO INITIALIZE ALL THE TILES, SO THEY CAN BE DESTROYED
    }

    /**
     * Performs additional initialization steps for the game board after the main setup.
     * This method updates the visual components of the game board and reflects the
     * current state of the tiles. It ensures the board image is set, populates the grid pane
     * with tile images, and updates the label displaying the number of removed tiles.
     *
     * @throws IOException if there is an error retrieving or loading the resources required
     *         to initialize the board or populate its components.
     */
    public void postinItialize() throws IOException {
        setBoardImageView();
        populateGridPaneWithTiles();
        myLabelNumberOfTiles.setText(String.valueOf(numberOfRemovedTiles));
    }


    /**
     * Switches the current scene of the JavaFX application to a predefined "MidGame" scene.
     * This method removes the current class from being a message listener for the client,
     * loads the new scene's FXML file, initializes its controller with the current client,
     * and sets up the stage to display the newly loaded scene.
     *
     * After the FXMLLoader loads the "MidGame" FXML, the controller associated with it is
     * retrieved and initialized. The current stage is updated to reflect the new scene,
     * and the stage is made visible.
     *
     * @throws IOException if the "MidGame" FXML file cannot be found or loaded, or if there
     *         is an issue during the initialization of the scene and its components.
     */
    public void switchToNextScene() throws IOException {
        getClient().removeMessageListener(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/midGame/MidGame.fxml"));

        root = loader.load();
        GUIController controller = loader.getController();
        controller.setClient(getClient());
        ((MidGameController) controller).postInitialize();

        stage = (Stage) (myErrorGroup.getScene().getWindow());
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


    /**
     * Populates the `GridPane` component (`myGridPane1`) with tile images based on the current game board state.
     *
     * This method retrieves the current board state from the server by sending a {@link GetBoardRequest} through the
     * {@link Client}. The response, containing a two-dimensional array of objects, is used to
     * dynamically fill a specific subset of the `GridPane` with tile images. Each tile is represented as an
     * {@link ImageView} node that is configured and positioned within the `GridPane` according to its coordinates
     * and rotation.
     *
     * For each tile that exists in the defined range of rows and columns, the following is performed:
     * - The image corresponding to the tile is loaded from the resource directory as a `.jpg` file.
     * - An {@link ImageView} is created for the tile image and configured with specific dimensions and rotation.
     * - The {@link ImageView} is added to `myGridPane1` at the appropriate position, adjusted by an offset.
     *
     * Any tiles outside the specified range or tiles that are `null` in the response are skipped.
     *
     * @throws IOException if there is an issue retrieving the board state from the server or loading the tile images.
     */
    public void populateGridPaneWithTiles() throws IOException {
        Client client = getClient();
        GetBoardResponse response = (GetBoardResponse) client.sendRequest(new GetBoardRequest());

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
    }


    /**
     * Adds an event listener to monitor changes in the `myGridPane1`'s children. This method ensures that any
     * new nodes of type {@link ImageView} added to the grid pane are equipped with a mouse click event handler.
     *
     * The mouse click event handler is responsible for performing specific actions, such as processing tile
     * interactions, when an {@link ImageView} within the grid pane is clicked. This method is primarily intended
     * to enable dynamic handling of tiles added to the grid during the application's lifecycle.
     */
    public void setupDestroy (){
        myGridPane1.getChildren().addListener((ListChangeListener<? super Node>) (c) -> {
            while (c.next()) {
                for (Node node : c.getAddedSubList()) {
                    if (node instanceof ImageView ) {
                        node.setOnMouseClicked(this::handleGridTileClicked);
                    }
                }
            }
        });
    }

    /**
     * Sets the background image of the game board based on the current match type.
     *
     * This method sends a {@link GetMatchTypeRequest} to the server to retrieve the current {@link MatchType}.
     * If the match type is {@link MatchType#LEARNING}, it loads and sets a predefined image as the
     * background of the game board by updating the {@code myImageDashBoard} UI component.
     *
     * @throws RuntimeException if an {@link IOException} occurs while sending the request to the server.
     */
    public void setBoardImageView() {
        GetMatchTypeResponse getMatchTypeResponse = null;
        try {
            getMatchTypeResponse = (GetMatchTypeResponse) getClient().sendRequest(new GetMatchTypeRequest());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if(getMatchTypeResponse.getMatchType() == MatchType.LEARNING){
            Image image = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/cardboard-1.jpg"));
            myImageDashBoard.setImage(image);
        }
    }


    /**
     * This method reacts to a user clicking on a tile represented by an {@link ImageView} and performs
     * various actions such as updating the tile's state, removing it from the grid, and reflecting the
     * change visually in other components of the GUI.
     *
     * @param event the {@link MouseEvent} triggered by a mouse click on a grid tile
     */
    public void handleGridTileClicked(MouseEvent event)  {
        ImageView clickedTile = (ImageView) event.getSource();

        if(clickedTile.getImage() != null){
            Client client = getClient();
            RemoveTileResponse response = null;
            try {
                Pair<Integer, Integer> coords = getRowCol(clickedTile);
                response = (RemoveTileResponse) client.sendRequest(new RemoveTileRequest(coords.getKey()+5, coords.getValue()+4));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            if(response.isOk()){
                numberOfRemovedTiles ++;
                myLabelNumberOfTiles.setText(String.valueOf(numberOfRemovedTiles));

                Image image = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/tile_face_down.png"));
                ImageView imageView = new ImageView(image);

                imageView.setFitWidth(300);
                imageView.setFitHeight(300);

                imageView.setTranslateY(- numberOfRemovedTiles*10);

                myStackPaneRemovedTiles.getChildren().add(imageView);

                clickedTile.setImage(null);
                clickedTile.setRotate(0);
            }
        }

    }

    /**
     * Retrieves the row and column indices of the specified {@link ImageView} within the {@code myGridPane1}.
     * If the provided {@link ImageView} is not found as a child of the grid pane, this method returns {@code null}.
     *
     * @param imageView the {@link ImageView} node whose position is to be determined within the grid pane
     * @return a {@link Pair} containing the row and column indices of the {@link ImageView}, or {@code null}
     *         if the node is not found in the grid pane
     */
    public Pair<Integer, Integer> getRowCol(ImageView imageView){
        for(Node node : myGridPane1.getChildren()){
            if(node == imageView){
                Integer column = GridPane.getColumnIndex(node);
                Integer row = GridPane.getRowIndex(node);
                return new Pair<>(row, column);
            }
        }
        return null;
    }

    /**
     * Handles the "Next" button action in the game board interface. This method
     * communicates with the server to send an {@link EndFixingRequest} and process
     * the server response. If the operation is successful, it removes the current
     * class as a message listener, loads the next scene, and transitions to it.
     * Otherwise, it displays an error message in the UI.
     *
     * @param event the {@link ActionEvent} triggered by clicking the "Next" button
     * @throws IOException if there is an error in loading the FXML file or transitioning to the next scene
     */
    public void NextButton(ActionEvent event) throws IOException {
        Client client = getClient();
        EndFixingResponse response = (EndFixingResponse) client.sendRequest(new EndFixingRequest());

        if(response.isOk()){
            getClient().removeMessageListener(this);
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/gameBoard/LoadingGameBoard.fxml"));

            root = loader.load();
            GUIController controller = loader.getController();
            controller.setClient(getClient());

            stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }else {
            myErrorGroup.setVisible(true);
        }
    }




    @Override
    public void onMessageReceived(Message message) {
        if(message instanceof ErrorPhaseEndedMessage){
            Platform.runLater(()->{
                try {
                    switchToNextScene();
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
