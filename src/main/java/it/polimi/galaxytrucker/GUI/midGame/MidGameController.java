package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Messages.Message;
import javafx.fxml.FXML;
import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.Optional;

public class MidGameController extends GUIController {
    @FXML
    private GridPane myGridPane1;
    @FXML
    private AnchorPane myAnchorPaneInfobox;
    @FXML
    private Label myLabelinfo;

    public void initialize() {
        myAnchorPaneInfobox.setVisible(false);
        populateGridPaneWithImages();   // DA LEVARE
        setupImageClickHandlers();      // HANDLER FOR MANIPULATING THE CLICK ON GRIDPANE1'S CELL
        setupOutsideClickHandler();     // HANDLER FOR REMOVING INFOBOX WHEN CLICKED OUTSIDE THE GRIDPANE
    }

    public void postInitialize(){

    }

    private void setupImageClickHandlers() {
        // Aggiunge un handler di click a tutte le ImageView nella GridPane
        for (Node node : myGridPane1.getChildren()) {
            if (node instanceof ImageView) {
                node.setOnMouseClicked(this::handleImageClick);
            }
        }
    }

    private void handleImageClick(MouseEvent event) {
        ImageView clickedImage = (ImageView) event.getSource();
        int col = GridPane.getColumnIndex(clickedImage);
        int row = GridPane.getRowIndex(clickedImage);

        final double OFFSET_X = 70;
        final double OFFSET_Y = 50;

        Point2D imageSceneCoords = clickedImage.localToScene(0, 0);
        Point2D imageLocalCoords = myGridPane1.sceneToLocal(imageSceneCoords);

        myAnchorPaneInfobox.setLayoutX(imageLocalCoords.getX() + myGridPane1.getLayoutX() + OFFSET_X);
        myAnchorPaneInfobox.setLayoutY(imageLocalCoords.getY() + myGridPane1.getLayoutY() + OFFSET_Y);

        // Rende visibile l'infobox
        myAnchorPaneInfobox.setVisible(true);

        updateInfoboxContent(row, col);
    }

    // DA LEVARE
    private void updateInfoboxContent(int row, int col) {
        myLabelinfo.setText("Cella " + row + "," + col);
    }




    private boolean isDescendant(Node parent, Node target) {
        Node current = target;
        while (current != null) {
            if (current == parent) return true;
            current = current.getParent();
        }
        return false;
    }


    private void setupOutsideClickHandler() {
        javafx.application.Platform.runLater(() -> {
            myGridPane1.getScene().addEventFilter(MouseEvent.MOUSE_PRESSED, event -> {
                Node target = (Node) event.getTarget();
                if (!isDescendant(myGridPane1, target) && !isDescendant(myAnchorPaneInfobox, target)) {
                    myAnchorPaneInfobox.setVisible(false);
                }
            });
        });
    }






    // DA LEVARE
    public void populateGridPaneWithImages() {
        String[] imagePaths = {
                "GT-new_tiles_16_for web.jpg",
                "GT-new_tiles_16_for web2.jpg",
                "GT-new_tiles_16_for web3.jpg"
        };

        for (int col = 0; col < 3; col++) {
            Image image = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/" + imagePaths[col]));
            ImageView imageView = new ImageView(image);

            imageView.setFitWidth(95);
            imageView.setFitHeight(95);
            imageView.setPreserveRatio(true);

            myGridPane1.add(imageView, col, 0);
        }
    }



//    public void showCustomPopup() {
//        Stage popupStage = new Stage();
//        popupStage.initModality(Modality.APPLICATION_MODAL); // Blocca la finestra principale
//        popupStage.setTitle("Popup personalizzato");
//
//        Label label = new Label("Questo è un popup personalizzato!");
//        Button closeButton = new Button("Chiudi");
//        closeButton.setOnAction(e -> popupStage.close());
//
//        VBox layout = new VBox(10);
//        layout.getChildren().addAll(label, closeButton);
//        layout.setStyle("-fx-padding: 20; -fx-alignment: center;");
//
//        Scene scene = new Scene(layout, 250, 150);
//        popupStage.setScene(scene);
//        popupStage.showAndWait();
//    }


    @Override
    public void onMessageReceived(Message message) {
        // Implementazione esistente
    }
}