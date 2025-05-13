package it.polimi.galaxytrucker.GUI.gameBoard;

import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.FixErrorsMessages.ErrorPhaseStartedMessage;
import it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages.DiscardedTilesUpdatedMessage;
import it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages.HourglassUpdatedMessage;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.*;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.*;
import javafx.animation.RotateTransition;
import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Messages.Message;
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
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.util.Pair;

import java.io.IOException;
import java.net.URL;
import java.util.*;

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

    public void handleTilePressed(MouseEvent event) {
        if (myImageCurrentTile.getImage() != null) {
            lockAllGridPane1TilesExcept(null);  //when I press on the image, all others images in gridPane1 are blocked
            startDrag(myImageCurrentTile, event);
        }
    }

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

    public void handleTileDragged(MouseEvent event) {
        if (draggedTile != null) {
            draggedTile.setLayoutX(event.getSceneX() - dragOffsetX);
            draggedTile.setLayoutY(event.getSceneY() - dragOffsetY);
        }
    }

    public void handleGridTileDragged(MouseEvent event) {
        handleTileDragged(event);
    }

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
                    System.out.println("Place tile response: "+response.isOk());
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


    public void handleGridTileReleased(MouseEvent event) {
        try {
            handleTileReleased(event);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void cleanupAfterDrag() {
        draggedTile = null;
        sourceTile = null;
    }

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






    //      -   HANDLE KEEP TILE    -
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

    public void addTileToGridPane2(int col, int row, ImageView newTile) throws IOException {
        Client client = getClient();
        ReserveComponentResponse response = (ReserveComponentResponse) client.sendRequest(new ReserveComponentRequest(newTile.getImage().getUrl()));
        if(response.isOk()){
            myGridPane2.add(newTile, col, row);
            myImageCurrentTile.setImage(null);
            myButtonDraw.setDisable(false);
        }
    }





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







    //              -       DISCARD TILE        -

    public void handleDiscardButton(ActionEvent event) throws IOException {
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









    //              -       DRAW TILE         -

    public void handleNewTileButton(ActionEvent event) throws IOException {
        Pair<Integer, Integer> rowCol = getRowCol(lastPlacedTile);
        if(lastPlacedTile != null){
            System.out.println(rowCol.getKey());
            System.out.println(rowCol.getValue());
            PlaceTileResponse placeTileResponse = (PlaceTileResponse) getClient().sendRequest(new PlaceTileRequest(lastPlacedTile.getImage().getUrl(), (int) lastPlacedTile.getRotate(), rowCol.getValue(), rowCol.getKey()));
            System.out.println("Place tile response: "+placeTileResponse.isOk());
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










    //              -   VIEW DISCARDED TILES    -
    public void handleViewDiscardedTilesButton(ActionEvent event) throws IOException {
        myBorderPaneDiscardedTiles.setVisible(true);
        updateDiscardedTilesImages();
    }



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







    //          -   VIEW MISSION CARDS  -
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



















    //      -   HOURGLASS   -
    public void animationHourglass (Button button){
        RotateTransition rotate = new RotateTransition();
        rotate.setNode(button);
        rotate.setDuration(Duration.millis(700));
        rotate.setCycleCount(1);
        rotate.setByAngle(180);
        rotate.setAxis(Rotate.Z_AXIS);
        rotate.play();
    }

    public void rotateHourglass (ActionEvent event) throws IOException {
        Client client = getClient();
        FlipHourglassResponse response = (FlipHourglassResponse) client.sendRequest(new FlipHourglassRequest());
        if (response.isOk() == true){
            animationHourglass(myButtonHourglass);
        }else {
            myButtonHourglass.setDisable(true);
        }
    }







    //          -   END ASSEMBLY    -
    public void endAssembly(ActionEvent event){
        myAnchorPaneChoosePosition.setVisible(true);
    }

    public void setPosition(ActionEvent event) throws IOException {
        RadioButton rButton = (RadioButton) event.getSource();
        String text = rButton.getText();
        position = Integer.parseInt(text);

        if(position != 0){
            myButtonNextMenu.setDisable(false);
        }
    }

    public void backToAssembly(ActionEvent event) throws IOException{
        position = 0;
        myButtonNextMenu.setDisable(true);
        myAnchorPaneChoosePosition.setVisible(false);

        if (positionGroup != null) {
            positionGroup.selectToggle(null);
        }
    }

    public void switchToNextScene(ActionEvent event) throws IOException {
        Client client = getClient();
        EndShipResponse response = (EndShipResponse) client.sendRequest(new EndShipRequest(position));
        if(response.isOk()) {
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
            System.out.println(" Can't take position value");
        }
    }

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