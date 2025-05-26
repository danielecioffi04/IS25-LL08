package it.polimi.galaxytrucker.GUI.gameBoard;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.FixErrorsMessages.ErrorPhaseStartedMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages.DiscardedTilesUpdatedMessage;
import it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages.HourglassUpdatedMessage;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.*;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.*;
import javafx.animation.RotateTransition;
import javafx.application.Platform;
import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Point2D;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.util.Pair;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class GameBoardController extends GUIController implements Initializable {
    @FXML
    private AnchorPane myAnchorPane;
    @FXML
    private ImageView myImageCurrentTile;
    @FXML
    private GridPane myGridPane1;
    @FXML
    private Button myButtonLeftArrow;
    @FXML
    private Button myButtonRightArrow;
    @FXML
    private GridPane myGridPane2;
    @FXML
    private BorderPane myBorderPaneDiscardedTiles;
    @FXML
    private HBox myHBoxDiscardedTiles;
    @FXML
    private Button myButtonMissionCard1;
    @FXML
    private Button myButtonMissionCard2;
    @FXML
    private Button myButtonMissionCard3;
    @FXML
    private ImageView myImageCard1;
    @FXML
    private ImageView myImageCard2;
    @FXML
    private ImageView myImageCard3;
    @FXML
    private AnchorPane myAnchorPaneMissionCards;
    @FXML
    private Button myButtonHourglass;
    @FXML
    private Label myLabelMissionCards;
    @FXML
    private AnchorPane myAnchorPaneChoosePosition;
    @FXML
    private Button myButtonNextMenu;
    @FXML
    private ToggleGroup positionGroup;
    @FXML
    private Label myLabelTime;
    @FXML
    private Button myButtonDraw;
    @FXML
    private ImageView myImageDashBoard;
    @FXML
    private Group myErrorGroup;
    @FXML
    private Label myLabelError;


    private ImageView draggedTile = null;
    private double dragOffsetX, dragOffsetY;
    private ImageView sourceTile = null;
    private ImageView selectedGridTile = null;
    private List<ImageView> lockedTiles = new ArrayList<>();
    private ImageView lastPlacedTile = null;
    private ImageView selectedDiscardedTile = null;     // variable for manage discarded tiles in the scrollPane
    // variables for manage the view of mission cards
    private Button currentMissionButton = null;
    private boolean missionCardsVisible = false;
    private int position = 0;
    private int pileIndex;
    private Parent sourceLastPlaced;
    private Parent sourceDraggedTile;

    private Stage stage;
    private Scene scene;
    private Parent root;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTileDragAndDrop();
        setupGridTileDragAndDrop(myGridPane1);
        setupGridTileDragAndDrop(myGridPane2);

        myBorderPaneDiscardedTiles.setVisible(false);
        myAnchorPaneMissionCards.setVisible(false);
        myAnchorPaneChoosePosition.setVisible(false);
        myButtonHourglass.setDisable(true);
    }




    /**
     * Configures the drag-and-drop functionality for the current tile in the game board.
     *
     * When a player interacts with the current tile:
     * - The drag operation begins on mouse press, initializing necessary constraints.
     * - The tile's position updates dynamically during the drag, based on cursor movement.
     * - On release, the method completes the drag operation by placing the tile into
     *   its corresponding grid or resetting its state, while ensuring game-specific rules are respected.
     *
     */
    public void setupTileDragAndDrop() {
        myImageCurrentTile.setOnMousePressed(this::handleTilePressed);
        myImageCurrentTile.setOnMouseDragged(this::handleTileDragged);
        myImageCurrentTile.setOnMouseReleased(event -> {
            try {
                handleTileReleased(event);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

    }

    /**
     * Performs post-initialization tasks for the game board interface.
     *
     * Key functionalities:
     * - Retrieves the central tile information and places its corresponding image
     *   in the grid layout.
     * - Determines the match type (e.g., learning mode or standard mode) and adapts
     *   the interface:
     *   - In learning mode:
     *     - Sets the time indicator to "Infinite".
     *     - Updates the background dashboard to display a specific image.
     *     - Disables and hides the mission card buttons.
     *   - In standard mode:
     *     - Updates the background dashboard to display an alternate image.
     *
     * @throws IOException if an error occurs during communication with the server
     *                     or while loading resources.
     */
    public void postInitialize() throws IOException {
        Client client = getClient();

        try {
            GetCentralTileResponse response = (GetCentralTileResponse) getClient().sendRequest(new GetCentralTileRequest());
            String imageName = response.getCentralCabinImage();

            Image image = new Image(getClass().getResourceAsStream(imageName+".jpg"));
            ImageView centralTile = new ImageView(image);
            centralTile.setFitWidth(95);
            centralTile.setFitHeight(95);
            myGridPane1.add(centralTile, 3,2);



            GetMatchTypeResponse response2 = (GetMatchTypeResponse) getClient().sendRequest(new GetMatchTypeRequest());

            if(response2.getMatchType() == MatchType.LEARNING){
                // infinite time
                myLabelTime.setText("Infinite");
                // carboard
                Image backgroundLearning = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/cardboard-1.jpg"));
                myImageDashBoard.setImage(backgroundLearning);
                // mission cards disabled
                myButtonMissionCard1.setDisable(true);
                myButtonMissionCard1.setVisible(false);
                myButtonMissionCard2.setDisable(true);
                myButtonMissionCard2.setVisible(false);
                myButtonMissionCard3.setDisable(true);
                myButtonMissionCard3.setVisible(false);

            }else{
                Image backgroundLevel2 = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/cardboard-1b.jpg"));
                myImageDashBoard.setImage(backgroundLevel2);
            }


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Configures drag-and-drop behavior for grid tiles within the specified {@code GridPane}.
     *
     * This method sets up event handlers for mouse interactions with {@code ImageView} nodes added
     * to the provided {@code GridPane}. It enables functionality such as:
     * - Initializing drag-and-drop on mouse press.
     * - Handling tile selection on mouse click.
     * - Updating the tile's position during drag operations.
     * - Finalizing or resetting state on mouse release while adhering to game-specific rules.
     *
     * @param gridPane the {@code GridPane} component wherein tile drag-and-drop functionalities are configured.
     */
    public void setupGridTileDragAndDrop(GridPane gridPane) {
        gridPane.getChildren().addListener((ListChangeListener<? super Node>) (c) -> {
            while (c.next()) {
                for (Node node : c.getAddedSubList()) {
                    if (node instanceof ImageView  && !(GridPane.getColumnIndex(node) == 3 && GridPane.getRowIndex(node) == 2)) {
                        node.setUserData(gridPane);
                        node.setOnMousePressed(this::handleGridTilePressed);
                        node.setOnMouseClicked(this::handleGridTileClicked);
                        node.setOnMouseDragged(this::handleGridTileDragged);
                        node.setOnMouseReleased(this::handleGridTileReleased);
                    }
                }
            }
        });
    }

    /**
     * Handles the click event on a grid tile within the game board.
     *
     * This method is invoked when a grid tile is clicked. It performs the following actions:
     * - Ignores the event if the clicked tile is either the current tile being dragged or belongs to the list of locked tiles.
     * - Toggles the selection state of the clicked tile. If the tile is already selected, it is deselected;
     *   otherwise, it becomes the newly selected tile.
     *
     * @param event the {@code MouseEvent} triggered by the tile click.
     */
    public void handleGridTileClicked(MouseEvent event) {
        ImageView clickedTile = (ImageView) event.getSource();

        if (clickedTile == myImageCurrentTile || lockedTiles.contains(clickedTile)) {
            return;
        }

        if (selectedGridTile == clickedTile) {
            selectedGridTile = null;
        } else {
            selectedGridTile = clickedTile;
        }
    }

    /**
     * Handles the mouse press event on the current tile in the game board.
     *
     * This method is triggered when the user presses on the tile. It performs the following actions:
     * - Checks if the tile has an image assigned to it.
     * - Locks all other tiles in the first grid pane, except the currently pressed tile,
     *   to prevent interaction during drag operations.
     * - Initiates the drag operation for the currently pressed tile.
     *
     * @param event the {@code MouseEvent} triggered by pressing on the tile.
     */
    public void handleTilePressed(MouseEvent event) {
        if (myImageCurrentTile.getImage() != null) {
            lockAllGridPane1TilesExcept(null);  //when I press on the image, all others images in gridPane1 are blocked
            startDrag(myImageCurrentTile, event);
        }
    }

    /**
     * Handles the press event on a grid tile in the game board.
     *
     * This method is triggered when a tile within the grid is pressed. It performs the following actions:
     * - Prevents any interaction if the tile is among the locked tiles.
     * - Locks all tiles in the first grid pane except the currently pressed tile, or unlocks them if the
     *   pressed tile is not part of the first grid pane.
     * - Updates the source of the tile for drag operation initiation.
     * - Starts the drag operation for the selected tile.
     *
     * @param event the {@code MouseEvent} triggered when the tile is pressed.
     */
    public void handleGridTilePressed(MouseEvent event) {
        ImageView clickedTile = (ImageView) event.getSource();
        if (lockedTiles.contains(clickedTile)) {    //if i click on a blocked tile, I can't do anithing on that
            return;
        }

        if (clickedTile.getParent() == myGridPane1) {
            lockAllGridPane1TilesExcept(clickedTile);
        } else {
            lockAllGridPane1TilesExcept(null);
        }

        sourceTile = clickedTile;
        selectedGridTile = sourceTile;
        startDrag(sourceTile, event);
    }

    /**
     * Locks all tiles in the first grid pane except the specified {@code exception} tile.
     *
     * This method iterates through all child nodes of the {@code myGridPane1} and disables mouse
     * interaction for all {@code ImageView} tiles, except for the provided {@code exception}
     * tile. It also resets the opacity of the non-exception tiles to 1.0.
     *
     * @param exception the {@code ImageView} tile to exclude from being locked; if {@code null},
     *                  all tiles in the grid pane will be locked.
     */
    private void lockAllGridPane1TilesExcept(ImageView exception) {
        for (Node node : myGridPane1.getChildren()) {
            if (node instanceof ImageView) {
                ImageView tile = (ImageView) node;
                if (tile != exception) {
                    //lockedTiles.add(tile);
                    tile.setOnMousePressed(null);
                    tile.setOnMouseDragged(null);
                    tile.setOpacity(1.0);
                }
            }
        }
    }

    /**
     * Initiates the drag operation for a specified {@code ImageView} source tile.
     *
     * This method prepares the necessary parameters and visual elements for a drag-and-drop
     * operation. It creates a translucent copy of the source tile and updates its position
     * to follow the mouse movements. The method also calculates the drag offset to ensure the
     * tile appears correctly aligned with the cursor throughout the drag process.
     *
     * @param source the {@code ImageView} tile being dragged. Its image and properties are
     *               used to initialize the draggable copy.
     * @param event  the {@code MouseEvent} that triggered the drag operation, providing
     *               information about the cursor's initial position.
     */
    public void startDrag(ImageView source, MouseEvent event) {
        sourceDraggedTile = source.getParent();
        draggedTile = new ImageView(source.getImage());
        draggedTile.setFitWidth(source.getFitWidth());
        draggedTile.setFitHeight(source.getFitHeight());
        draggedTile.setOpacity(0.7);
        draggedTile.setRotate(source.getRotate());

        dragOffsetX = event.getX();
        dragOffsetY = event.getY();

        draggedTile.setLayoutX(event.getSceneX() - dragOffsetX);
        draggedTile.setLayoutY(event.getSceneY() - dragOffsetY);

        myAnchorPane.getChildren().add(draggedTile);
    }


    /**
     * Handles the drag event for a tile in the game board.
     *
     * This method updates the position of the currently dragged tile based on
     * the movement of the mouse cursor. The new position is calculated by maintaining
     * an offset so the tile aligns correctly under the cursor during the drag operation.
     *
     * @param event the {@code MouseEvent} triggered during the drag operation, containing
     *              information about the current cursor position.
     */
    public void handleTileDragged(MouseEvent event) {
        if (draggedTile != null) {
            draggedTile.setLayoutX(event.getSceneX() - dragOffsetX);
            draggedTile.setLayoutY(event.getSceneY() - dragOffsetY);
        }
    }

    /**
     * Handles the drag event for a grid tile within the game board.
     *
     * This method delegates the drag operation to {@code handleTileDragged}, which updates
     * the position of the currently dragged tile based on the movement of the mouse cursor.
     *
     * @param event the {@code MouseEvent} triggered during the drag operation, containing
     *              information about the current cursor position.
     */
    public void handleGridTileDragged(MouseEvent event) {
        handleTileDragged(event);
    }


    /**
     * Handles the release of a tile after it is dragged and dropped within a UI grid pane.
     * This method validates the drop location, adds the tile to the target grid pane if the
     * position is valid, and manages interactions for game-specific logic, including client
     * server communication for updating the game state.
     *
     * @param event The {@code MouseEvent} that triggered this action, providing details
     *              about the position and context of the tile release.
     * @throws IOException If there is an error during communication while processing the tile placement.
     */
    public void handleTileReleased(MouseEvent event) throws IOException {
        if (draggedTile != null) {
            myAnchorPane.getChildren().remove(draggedTile);

            Point2D grid1Point = myGridPane1.sceneToLocal(event.getSceneX(), event.getSceneY());
            boolean isValidPosition = false;
            int column = -1, row = -1;
            GridPane targetGrid = null;

            if (myGridPane1.boundsInLocalProperty().get().contains(grid1Point)) {
                int cellSize = 95;
                column = (int) (grid1Point.getX() / cellSize);
                row = (int) (grid1Point.getY() / cellSize);

                isValidPosition = (column >= 0 && column < myGridPane1.getColumnCount() &&
                        row >= 0 && row < myGridPane1.getRowCount()
                        && (row != 0 || (column != 5 && column != 6)));


                targetGrid = myGridPane1;
            }

            if (isValidPosition && targetGrid != null) {
                if(isValidPosition && myImageCurrentTile.getImage() == null) myButtonDraw.setDisable(false);
                else myButtonDraw.setDisable(true);

                if (sourceTile != null && sourceTile.getUserData() != null) {
                    ((GridPane)sourceTile.getUserData()).getChildren().remove(sourceTile);
                }

                ImageView newTile = new ImageView(draggedTile.getImage());
                newTile.setFitWidth(95);
                newTile.setFitHeight(95);
                newTile.setRotate(draggedTile.getRotate());
                newTile.setUserData(targetGrid);

                // keep all the interactions on
                newTile.setOnMousePressed(this::handleGridTilePressed);
                newTile.setOnMouseClicked(this::handleGridTileClicked);
                newTile.setOnMouseDragged(this::handleGridTileDragged);
                newTile.setOnMouseReleased(event1 -> {
                    try {
                        handleGridTileReleased(event1);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                });

                //sourceDraggedTile = draggedTile.getParent();
                targetGrid.add(newTile, column, row);
                selectedGridTile = newTile;

                PlaceTileResponse response = null;

                // add the tile to the blocked tiles' list
                if (lastPlacedTile != null && lastPlacedTile.getParent() == myGridPane1) {
                    Pair<Integer, Integer> rowCol = getRowCol(lastPlacedTile);
                    Client client = getClient();
                    response = (PlaceTileResponse) client.sendRequest(new PlaceTileRequest(lastPlacedTile.getImage().getUrl(), (int) lastPlacedTile.getRotate(), rowCol.getValue(), rowCol.getKey()));
                    if(response.isOk()){
                        myErrorGroup.setVisible(false);
                        lockedTiles.add(lastPlacedTile);
                        lastPlacedTile.setOnMousePressed(null);
                        lastPlacedTile.setOnMouseDragged(null);
                    }else{
                        myErrorGroup.setVisible(true);
                        if(sourceDraggedTile != myGridPane2){
                            if(isCellEmpty(myGridPane2,0,0)) myGridPane2.add(lastPlacedTile, 0, 0);
                            else myGridPane2.add(lastPlacedTile, 1, 0);
                            myImageCurrentTile.setImage(newTile.getImage());
                        }
                        else{
                            myImageCurrentTile.setImage(lastPlacedTile.getImage());
                            if(isCellEmpty(myGridPane2,0,0)) myGridPane2.add(newTile, 0, 0);
                            else myGridPane2.add(newTile, 1, 0);
                        }
                        myGridPane1.getChildren().remove(newTile);
                        myGridPane1.getChildren().remove(lastPlacedTile);

                    }
                }
                if(response == null) lastPlacedTile = newTile;
                if(response != null && response.isOk()) lastPlacedTile = newTile;

                if(sourceTile == null && response == null){
                    myImageCurrentTile.setImage(null);
                    myImageCurrentTile.setRotate(0);
                }

                if (sourceTile == null && response != null && response.isOk()) {
                    myImageCurrentTile.setImage(null);
                    myImageCurrentTile.setRotate(0);
                }

                if(myImageCurrentTile.getImage() == null) myButtonDraw.setDisable(false);
            }
            cleanupAfterDrag();
        }
    }

    /**
     * Retrieves the row and column indices of the specified ImageView within a GridPane.
     *
     * @param imageView the ImageView whose position within the GridPane is to be determined
     * @return a Pair containing the row index as the first value and column index as the second value,
     *         or null if the ImageView is not found within the GridPane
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
     * Handles the event when a grid tile is released.
     *
     * @param event the MouseEvent triggered by the tile release action
     */
    public void handleGridTileReleased(MouseEvent event) {
        try {
            handleTileReleased(event);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Cleans up the state after a drag-and-drop operation.
     *
     * This method resets the dragged tile and source tile references
     * to null, ensuring that any data associated with the drag operation
     * is cleared and the system is ready for the next interaction.
     */
    public void cleanupAfterDrag() {
        draggedTile = null;
        sourceTile = null;
    }

    /**
     * Rotates a tile based on the triggering button and the tile's current location.
     * The method adjusts the rotation of a tile located in one of the specific containers
     * or the current tile image view. Rotation is applied in increments of 90 degrees,
     * either clockwise or counterclockwise, depending on the triggering button.
     *
     * @param event The ActionEvent triggered by a button, determining the rotation direction.
     */
    public void rotateTile(ActionEvent event) {
        Button sourceButton = (Button) event.getSource();
        double rotationIncrement;

        if (sourceButton == myButtonLeftArrow) {
            rotationIncrement = -90;
        } else {
            rotationIncrement = 90;
        }
        // if tile is in gridPane1 and is not blocked, you can rotate it
        if (selectedGridTile != null && selectedGridTile.getParent() == myGridPane1 &&
                !lockedTiles.contains(selectedGridTile)) {
            selectedGridTile.setRotate((selectedGridTile.getRotate() + rotationIncrement) % 360);
        }

        // if tile is in gridPane2 , you can rotate it
        else if (selectedGridTile != null && selectedGridTile.getParent() == myGridPane2) {
            selectedGridTile.setRotate((selectedGridTile.getRotate() + rotationIncrement) % 360);
        }

        // if tile is in the current imageView, you can rotate it
        else if (myImageCurrentTile.getImage() != null) {
            myImageCurrentTile.setRotate((myImageCurrentTile.getRotate() + rotationIncrement) % 360);
        }
    }


    /**
     * Handles the action when the "Keep" button is pressed. This method checks if the current tile has an image,
     * creates a new image tile, and places it into the second grid pane at the next available empty cell.
     *
     * @param event the {@code ActionEvent} triggered by pressing the "Keep" button
     * @throws IOException if an input or output exception occurs during the operation
     */
    public void handleKeepButton(ActionEvent event) throws IOException {
        if (myImageCurrentTile.getImage() != null) {
            ImageView newTile = new ImageView(myImageCurrentTile.getImage());
            newTile.setFitWidth(95);
            newTile.setFitHeight(95);

            if(isCellEmpty(myGridPane2,0,0)){
                addTileToGridPane2(0,0,newTile);
            }else if(isCellEmpty(myGridPane2,1,0)){
                addTileToGridPane2(1,0,newTile);
            }
        }
    }

    /**
     * Adds a tile to the GridPane at the specified column and row, while handling the
     * reservation of the component through the client. If the response indicates success,
     * the tile is added, and some UI components are updated accordingly.
     *
     * @param col The column index in the GridPane where the tile should be added.
     * @param row The row index in the GridPane where the tile should be added.
     * @param newTile The ImageView object representing the tile to be added.
     * @throws IOException If an error occurs during the reservation request.
     */
    public void addTileToGridPane2(int col, int row, ImageView newTile) throws IOException {
        Client client = getClient();
        ReserveComponentResponse response = (ReserveComponentResponse) client.sendRequest(new ReserveComponentRequest(newTile.getImage().getUrl()));
        if(response.isOk()){
            myGridPane2.add(newTile, col, row);
            myImageCurrentTile.setImage(null);
            myButtonDraw.setDisable(false);
        }
    }


    /**
     * Checks if a specified cell in the GridPane is empty.
     *
     * @param gridPane the GridPane to check for the cell's content
     * @param column the column index of the cell
     * @param row the row index of the cell
     * @return true if the specified cell is empty, false otherwise
     */
    public boolean isCellEmpty(GridPane gridPane, int column, int row) {
        for (Node node : gridPane.getChildren()) {
            Integer colIndex = GridPane.getColumnIndex(node);
            Integer rowIndex = GridPane.getRowIndex(node);

            if (colIndex == null) colIndex = -2000;
            if (rowIndex == null) rowIndex = -2000;

            if (colIndex == column && rowIndex == row) {
                return false;
            }
        }
        return true;
    }


    /**
     * Handles the discard button action. This method is triggered when the discard button
     * is clicked. It sends a discard tile request to the server with the image URL of the
     * currently selected tile. If the discard operation succeeds, the tile is removed and
     * the draw button is enabled. Otherwise, an error message is logged.
     *
     * @param event the ActionEvent triggered when the discard button is clicked
     * @throws IOException if an I/O error occurs while sending the discard tile request
     */
    public void handleDiscardButton(ActionEvent event) throws IOException {
        draggedTile = null;
        if (myImageCurrentTile.getImage() != null){
            Client client = getClient();
            DiscardTileResponse response = (DiscardTileResponse) client.sendRequest(new DiscardTileRequest(myImageCurrentTile.getImage().getUrl()));
            if(response.isOk()){
                myImageCurrentTile.setImage(null);
                myImageCurrentTile.setRotate(0);
                myButtonDraw.setDisable(false);
            }
            else {
                System.out.println("Problem: Client is not able to discard this tile");
            }
        }else {
            System.out.println("there is no tile to discard");
        }

    }


    /**
     * Handles the action triggered by the clicking of the "New Tile" button.
     * This method performs the following operations:
     * - Sends a request to place the last placed tile.
     * - Handles any errors during the placement of the tile by displaying appropriate error messages.
     * - Locks all tiles in the grid pane to prevent further modifications.
     * - Sends a request to draw a new tile after placing the previous one.
     * - Updates the UI to display the newly drawn tile.
     *
     * @param event the ActionEvent triggered when the "New Tile" button is clicked
     * @throws IOException if an error occurs during the handling of tile image resources or client requests
     */
    public void handleNewTileButton(ActionEvent event) throws IOException {
        Pair<Integer, Integer> rowCol = getRowCol(lastPlacedTile);
        if(lastPlacedTile != null){
            PlaceTileResponse placeTileResponse = (PlaceTileResponse) getClient().sendRequest(new PlaceTileRequest(lastPlacedTile.getImage().getUrl(), (int) lastPlacedTile.getRotate(), rowCol.getValue(), rowCol.getKey()));
            if(!placeTileResponse.isOk()){
                myErrorGroup.setVisible(true);
                myButtonDraw.setDisable(true);
                return;
            }
            else{
                myErrorGroup.setVisible(false);
                lastPlacedTile = null;
            }
        }

        // block all the tiles in gridPane1
        for (Node node : myGridPane1.getChildren()) {
            if (node instanceof ImageView) {
                ImageView tile = (ImageView) node;
                tile.setOnMousePressed(null);
                tile.setOnMouseDragged(null);
                tile.setOpacity(1.0);

                lockedTiles.add(tile);
            }
        }

        selectedGridTile = null;

        Client client = getClient();
        DrawTileResponse response = (DrawTileResponse) client.sendRequest(new DrawTileRequest());

        if (response == null){
            System.out.println("Problem : the response for a draw tile is null");
        }else {
            String imageName = response.getTileImage();
            URL imageUrl = getClass().getResource(imageName + ".jpg");
            if (imageUrl != null) {
                Image image = new Image(imageUrl.toExternalForm());
                myImageCurrentTile.setImage(image);
                myImageCurrentTile.setRotate(0);
            }
        }
        myButtonDraw.setDisable(true);
    }


    /**
     * Handles the action event triggered when the "View Discarded Tiles" button is clicked.
     * Sets the discarded tiles pane visibility to true and updates the images displayed in the discarded tiles section.
     *
     * @param event the action event that is triggered by clicking the "View Discarded Tiles" button
     * @throws IOException if an input or output exception occurs during the process
     */
    public void handleViewDiscardedTilesButton(ActionEvent event) throws IOException {
        myBorderPaneDiscardedTiles.setVisible(true);
        updateDiscardedTilesImages();
    }


    /**
     * Updates the display of discarded tile images in the user interface.
     *
     * This method retrieves a list of discarded tile image names from the server,
     * clears any previously displayed discarded tiles from the corresponding
     * user interface container, and adds new tile images to it. Each image added
     * is initialized with specific dimensions, preserved aspect ratio, tile name
     * stored in the user data, and a click event handler.
     *
     * @throws IOException if there is an error in retrieving the resources for the tile images.
     */
    private void updateDiscardedTilesImages() throws IOException {
        // get the list of discarded tiles
        Client client = getClient();
        ViewDiscardedTilesResponse response = (ViewDiscardedTilesResponse) client.sendRequest(new ViewDiscardedTilesRequest());
        ArrayList<String> discardedCards = response.getImages();

        // clear HBox in case new tiles were discarded
        myHBoxDiscardedTiles.getChildren().clear();

        //add every image in the list returned by the model
        for (String imageName : discardedCards) {
            URL imageUrl = getClass().getResource(imageName + ".jpg");
            Image image = new Image(imageUrl.toExternalForm());
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(160);
            imageView.setFitHeight(160);
            imageView.setPreserveRatio(true);
            imageView.setUserData(imageName);       //memorize the image's name of the tile in the userData
            imageView.setOnMouseClicked(this::handleDiscardedTileClick);    //initialize event's handler on the tile

            myHBoxDiscardedTiles.getChildren().add(imageView);
        }

    }

    /**
     * Handles the click event on a discarded tile. This method manages the selection
     * and visual indication (opacity) of a tile when it is clicked by the user.
     * It toggles the selection and ensures only one tile is visually highlighted at a time.
     *
     * @param event The MouseEvent triggered when a tile is clicked. Contains information
     *              about the source of the event, which should be an ImageView representing
     *              the clicked tile.
     */
    public void handleDiscardedTileClick(MouseEvent event) {
        ImageView clickedTile = (ImageView) event.getSource();

        // when clicked on the same tile go back to normal opacity
        if (clickedTile == selectedDiscardedTile) {
            selectedDiscardedTile = null;
            clickedTile.setOpacity(1.0);
        } else {
            // if it's not the first tile i clicked on, set the previous clicked tile to the normal opacity
            if (selectedDiscardedTile != null) {
                selectedDiscardedTile.setOpacity(1.0);
            }

            // update the new tile
            selectedDiscardedTile = clickedTile;
            clickedTile.setOpacity(0.7);
        }
    }


    /**
     * Handles the action for the back button. Performs operations when*/
    public void backButton(ActionEvent event) throws IOException {
        if (selectedDiscardedTile != null) {
            String selectedImageName = (String) selectedDiscardedTile.getUserData();

            Client client = getClient();
            ChooseDiscardedTileResponse response = (ChooseDiscardedTileResponse) client.sendRequest(new ChooseDiscardedTileRequest(selectedImageName));
            System.out.println("Selected image: " + selectedImageName);

            if(response.isOk()) {
                myImageCurrentTile.setImage(selectedDiscardedTile.getImage());
                myImageCurrentTile.setRotate(0);
            }

            selectedDiscardedTile.setOpacity(1.0);
            selectedDiscardedTile = null;

            selectedGridTile = null;    //must be null, in order to rotate it in the grid
        }

        myBorderPaneDiscardedTiles.setVisible(false);
    }


    /**
     * Handles the action of viewing mission cards. This method toggles the visibility
     * of mission cards based on the interaction with specific buttons. If the same button
     * is clicked again, it hides the mission cards and resets the associated states.
     * Otherwise, it displays the mission cards corresponding to the clicked button.
     *
     * @param event the ActionEvent triggered when a button is clicked. It determines
     *              which button initiated the method call.
     * @throws IOException if there is an error while handling actions related to mission card visuals.
     */
    public void viewMissionCards(ActionEvent event) throws IOException {
        myAnchorPaneMissionCards.setVisible(true);
        Button clickedButton = (Button) event.getSource();

        // if cards are visible and I re-clicked on the same block of mission cards, i make them invisible
        if (missionCardsVisible && clickedButton == currentMissionButton) {
            myImageCard1.setImage(null);
            myImageCard2.setImage(null);
            myImageCard3.setImage(null);
            myLabelMissionCards.setText(null);
            missionCardsVisible = false;
            currentMissionButton = null;
            myButtonMissionCard1.setDisable(false);
            myButtonMissionCard2.setDisable(false);
            myButtonMissionCard3.setDisable(false);
            myAnchorPaneMissionCards.setVisible(false);


            return;
        }

        // else, visualize the cards

        if (clickedButton == myButtonMissionCard1) {
            myButtonMissionCard2.setDisable(true);
            myButtonMissionCard3.setDisable(true);
            myLabelMissionCards.setText("Pile deck 1");
            pileIndex = 0;
            setImageMissionCard(pileIndex);

        } else if (clickedButton == myButtonMissionCard2) {
            myButtonMissionCard1.setDisable(true);
            myButtonMissionCard3.setDisable(true);
            myLabelMissionCards.setText("Pile deck 2");
            pileIndex = 1;
            setImageMissionCard(pileIndex);

        } else if (clickedButton == myButtonMissionCard3) {
            myButtonMissionCard1.setDisable(true);
            myButtonMissionCard2.setDisable(true);
            myLabelMissionCards.setText("Pile deck 3");
            pileIndex = 2;
            setImageMissionCard(pileIndex);
        }

        // update the state of visibility of the cards
        missionCardsVisible = true;
        currentMissionButton = clickedButton;
    }


    /**
     * Sets the images of mission cards from a specified pile index.
     * Retrieves card images from the client server and updates the image of three mission card views.
     *
     * @param pileIndex*/
    public void setImageMissionCard(int pileIndex) throws IOException {
        Client client = getClient();
        ViewCardsResponse response = (ViewCardsResponse) client.sendRequest(new ViewCardsRequest(pileIndex));

        if(response.isOk()) {
            ArrayList<String> listMissionCards = response.getImages();

            Image image0 = new Image(getClass().getResourceAsStream("/Images/Cards/"+listMissionCards.get(0)+".jpg"));
            Image image1 = new Image(getClass().getResourceAsStream("/Images/Cards/"+listMissionCards.get(1)+".jpg"));
            Image image2 = new Image(getClass().getResourceAsStream("/Images/Cards/"+listMissionCards.get(2)+".jpg"));

            myImageCard1.setImage(image0);
            myImageCard2.setImage(image1);
            myImageCard3.setImage(image2);

        }else {
            System.out.println("Problem: Client can't receive mission cards'pile ");
        }



    }


    /**
     * Animates a button by rotating it around its Z-axis to create an hourglass effect.
     *
     * @param button The button to apply the hourglass rotation animation.
     */
    public void animationHourglass (Button button){
        RotateTransition rotate = new RotateTransition();
        rotate.setNode(button);
        rotate.setDuration(Duration.millis(700));
        rotate.setCycleCount(1);
        rotate.setByAngle(180);
        rotate.setAxis(Rotate.Z_AXIS);
        rotate.play();
    }

    /**
     * Rotates an hourglass animation when triggered by an action event*/
    public void rotateHourglass (ActionEvent event) throws IOException {
        Client client = getClient();
        FlipHourglassResponse response = (FlipHourglassResponse) client.sendRequest(new FlipHourglassRequest());
        if (response.isOk() == true){
            animationHourglass(myButtonHourglass);
        }else {
            myButtonHourglass.setDisable(true);
        }
    }


    /**
     * Finalizes the current assembly process and updates the UI.
     *
     * @param event the ActionEvent triggered to call this method
     */
    public void endAssembly(ActionEvent event){
        myAnchorPaneChoosePosition.setVisible(true);
    }


    /**
     * Sets the position based on the ActionEvent triggered by a RadioButton.
     * The position is extracted from the text of the RadioButton and parsed into an integer.
     * Enables the next menu button if the position is not zero.
     *
     * @param event the ActionEvent triggered by the RadioButton selection
     * @throws IOException if an I/O error occurs during*/
    public void setPosition(ActionEvent event) throws IOException {
        RadioButton rButton = (RadioButton) event.getSource();
        String text = rButton.getText();
        position = Integer.parseInt(text);

        if(position != 0){
            myButtonNextMenu.setDisable(false);
        }
    }


    /**
     * Handles the action event to transition back to the assembly state.
     * It resets the position, disables certain UI elements, hides specific components,
     * and clears any selected toggle in the position group.
     *
     * @param event the ActionEvent triggered by the user interaction
     * @throws IOException if an input or output exception occurs during execution
     */
    public void backToAssembly(ActionEvent event) throws IOException{
        position = 0;
        myButtonNextMenu.setDisable(true);
        myAnchorPaneChoosePosition.setVisible(false);

        if (positionGroup != null) {
            positionGroup.selectToggle(null);
        }
    }


    /**
     * Handles the transition to the next scene in the application. This method checks the response
     * from the client after sending an EndShipRequest. If the response is valid, it loads the next
     * scene and transitions to it. Otherwise, it displays an error message.
     *
     * @param event The action event triggered by a user interaction, typically linked to a button press.
     * @throws IOException if an I/O error occurs during the loading of the next scene's FXML resource.
     */
    public void switchToNextScene(ActionEvent event) throws IOException {
        Client client = getClient();
        EndShipResponse response = (EndShipResponse) client.sendRequest(new EndShipRequest(position));
        if(response.isOk()) {
            myLabelError.setVisible(false);
            getClient().removeMessageListener(this);
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/gameBoard/LoadingGameBoard.fxml"));

            root = loader.load();
            GUIController controller = loader.getController();
            controller.setClient(getClient());
            stage = (Stage) (myGridPane1.getScene().getWindow());
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }
        else{
            myLabelError.setVisible(true);
        }
    }

    /**
     * Switches the current interface to the error fixing mode by loading
     * the ErrorCheckingGameBoard FXML file, initializing the corresponding controller,
     * and updating the current stage and scene.
     *
     * @throws IOException if there is an error during loading the FXML resource.
     */
    public void switchToFixErrors() throws IOException {
        getClient().removeMessageListener(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/gameBoard/ErrorCheckingGameBoard.fxml"));

        root = loader.load();
        GUIController controller = loader.getController();
        controller.setClient(getClient());
        ((ErrorCheckingGameBoardController) controller).postinItialize();

        stage = (Stage) (myGridPane1.getScene().getWindow());
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


    @Override
    public void onMessageReceived(Message message) {
        if(message instanceof HourglassUpdatedMessage){
            Platform.runLater(()->{
                HourglassUpdatedMessage hourglassMessage = (HourglassUpdatedMessage) message;
                myLabelTime.setText(Integer.toString(hourglassMessage.getRemainingTime()));

                if(Integer.parseInt(myLabelTime.getText()) == 0){
                    myButtonHourglass.setDisable(false);
                }
            });
        }
        if(message instanceof DisconnectedMessage){
            Platform.runLater(()->{
                try {
                    handleDisconnection(root, (Stage) myButtonMissionCard1.getScene().getWindow(), scene);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof DiscardedTilesUpdatedMessage){
            Platform.runLater(()->{
                DiscardedTilesUpdatedMessage discardMessage = (DiscardedTilesUpdatedMessage) message;
                ArrayList<String> discardedCards = discardMessage.getImages();

                // clear HBox in case new tiles were discarded
                myHBoxDiscardedTiles.getChildren().clear();

                //add every image in the list returned by the model
                for (String imageName : discardedCards) {
                    URL imageUrl = getClass().getResource(imageName + ".jpg");
                    Image image = new Image(imageUrl.toExternalForm());
                    ImageView imageView = new ImageView(image);
                    imageView.setFitWidth(160);
                    imageView.setFitHeight(160);
                    imageView.setPreserveRatio(true);
                    imageView.setUserData(imageName);       //memorize the image's name of the tile in the userData
                    imageView.setOnMouseClicked(this::handleDiscardedTileClick);    //initialize event's handler on the tile

                    myHBoxDiscardedTiles.getChildren().add(imageView);
                }
            });
        }
        if(message instanceof ErrorPhaseStartedMessage){
            Platform.runLater(()->{
                try {
                    switchToFixErrors();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }


}