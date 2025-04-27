package it.polimi.galaxytrucker.client.gui.gameBoard;

import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Random;

public class GameBoardController implements Initializable {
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

    private ImageView draggedTile = null;
    private double dragOffsetX, dragOffsetY;
    private ImageView sourceTile = null;
    private ImageView selectedGridTile = null;
    private List<ImageView> lockedTiles = new ArrayList<>();
    private ImageView lastPlacedTile = null;
    private ImageView selectedDiscardedTile = null;     //variable for manage discarded tiles in the scrollPane

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTileDragAndDrop();
        setupGridTileDragAndDrop(myGridPane1);
        setupGridTileDragAndDrop(myGridPane2);

        myBorderPaneDiscardedTiles.setVisible(false);
    }

    public void setupTileDragAndDrop() {
        myImageCurrentTile.setOnMousePressed(this::handleTilePressed);
        myImageCurrentTile.setOnMouseDragged(this::handleTileDragged);
        myImageCurrentTile.setOnMouseReleased(this::handleTileReleased);
    }

    public void setupGridTileDragAndDrop(GridPane gridPane) {
        gridPane.getChildren().addListener((ListChangeListener<? super Node>) (c) -> {
            while (c.next()) {
                for (Node node : c.getAddedSubList()) {
                    if (node instanceof ImageView) {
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
                    lockedTiles.add(tile);
                    tile.setOnMousePressed(null);
                    tile.setOnMouseDragged(null);
                    tile.setOpacity(1.0);
                }
            }
        }
    }

    public void startDrag(ImageView source, MouseEvent event) {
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

    public void handleTileReleased(MouseEvent event) {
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
                newTile.setOnMouseReleased(this::handleGridTileReleased);

                targetGrid.add(newTile, column, row);
                selectedGridTile = newTile;

                // add the tile to the blocked tiles' list
                if (lastPlacedTile != null && lastPlacedTile.getParent() == myGridPane1) {
                    lockedTiles.add(lastPlacedTile);
                    lastPlacedTile.setOnMousePressed(null);
                    lastPlacedTile.setOnMouseDragged(null);
                }
                lastPlacedTile = newTile;

                if (sourceTile == null) {
                    myImageCurrentTile.setImage(null);
                    myImageCurrentTile.setRotate(0);
                }
            }
            cleanupAfterDrag();
        }
    }

    public void handleGridTileReleased(MouseEvent event) {
        handleTileReleased(event);
    }

    public void cleanupAfterDrag() {
        draggedTile = null;
        sourceTile = null;
    }

    public void rotateTile(ActionEvent event) {
        Button sourceButton = (Button) event.getSource();
        double rotationIncrement = (sourceButton == myButtonLeftArrow) ? -90 : 90;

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

    public void handleKeepButton(ActionEvent event) {
        if (myImageCurrentTile.getImage() != null) {
            ImageView newTile = new ImageView(myImageCurrentTile.getImage());
            newTile.setFitWidth(95);
            newTile.setFitHeight(95);

            if(isCellEmpty(myGridPane2,0,0)){
                myGridPane2.add(newTile, 0, 0);
                myImageCurrentTile.setImage(null);
            }else if(isCellEmpty(myGridPane2,1,0)){
                myGridPane2.add(newTile, 1, 0);
                myImageCurrentTile.setImage(null);
            }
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




    //              -       DISCARD         -

    public void handleDiscardButton(ActionEvent event){
        myImageCurrentTile.setImage(null);
        myImageCurrentTile.setRotate(0);
    }

    public static int getRandomNumber() {
        return new Random().nextInt(4) + 2;  // 2-5
    }

    public String getRandomImage(){
        return "GT-new_tiles_16_for web" + getRandomNumber() + ".jpg";
    }

    public void handleNewTileButton(ActionEvent event) {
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

        String imagePath = "/Images/GUIGameBoard/" + getRandomImage();
        InputStream is = getClass().getResourceAsStream(imagePath);
        if (is != null) {
            Image image = new Image(is);
            myImageCurrentTile.setImage(image);
            myImageCurrentTile.setRotate(0);
        }
    }






    //              -   VIEW DISCARDED TILES    -
    public void handleViewDiscardedTilesButton(ActionEvent event){
        myBorderPaneDiscardedTiles.setVisible(true);
        updateDiscardedTilesImages();
    }

    // METODO TEMPORANEOOOO : ottengo lista di nomi di tessere scartate
    public List<String> getDiscardedCardsFromModel() {
        List<String> discardedCardsName = List.of(
                "GT-new_tiles_16_for web.jpg",
                "GT-new_tiles_16_for web2.jpg",
                "GT-new_tiles_16_for web3.jpg",
                "GT-new_tiles_16_for web.jpg",
                "GT-new_tiles_16_for web2.jpg",
                "GT-new_tiles_16_for web3.jpg"
        );
        return discardedCardsName;
    }

    private void updateDiscardedTilesImages() {

        List<String> discardedCards = getDiscardedCardsFromModel(); // Metodo da implementare da model

        //clear HBox in case new tiles were discarded
        myHBoxDiscardedTiles.getChildren().clear();

        //add every image in the list returned by the model
        for (String imageName : discardedCards) {
            Image image = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/"+imageName));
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


    public void handleBackButton(ActionEvent event){
        if (selectedDiscardedTile != null) {
            String selectedImageName = (String) selectedDiscardedTile.getUserData();

            myImageCurrentTile.setImage(selectedDiscardedTile.getImage());
            myImageCurrentTile.setRotate(0);

            System.out.println("Serveeeer update the list of discarded tile. there is no more" +selectedImageName );

            selectedDiscardedTile.setOpacity(1.0);
            selectedDiscardedTile = null;

            selectedGridTile = null;    //must be null, in order to rotate it in the grid
        }

        myBorderPaneDiscardedTiles.setVisible(false);
    }


}