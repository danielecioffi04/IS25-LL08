package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetBoardRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetTileInfosRequest;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetBoardResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetTileInfosResponse;
import it.polimi.galaxytrucker.Utils.DegreeConverter;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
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
    }

    public void postInitialize() throws IOException {
        populateGridPane();
        setupImageClickHandlers();      // HANDLER FOR MANIPULATING THE CLICK ON GRIDPANE1'S CELL
        setupOutsideClickHandler();     // HANDLER FOR REMOVING INFOBOX WHEN CLICKED OUTSIDE THE GRIDPANE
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

        // Coordinate reali tenendo conto di rotazioni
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


    private void updateInfoboxContent(int row,int col) throws IOException {
        GetTileInfosResponse getTileInfosResponse = (GetTileInfosResponse) getClient().sendRequest(new GetTileInfosRequest(row+5, col+4));
        System.out.println(getTileInfosResponse.getTitle());
        System.out.println(getTileInfosResponse.getBody());

        if(getTileInfosResponse.getTitle() == null) myLabelinfo.setText("No infos on this tile");
        else myLabelinfo.setText(getTileInfosResponse.getTitle()+"\n"+getTileInfosResponse.getBody());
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
    public void populateGridPane() throws IOException {
        Client client = getClient();
        GetBoardResponse response = (GetBoardResponse) client.sendRequest(new GetBoardRequest());
        System.out.println(response.getTiles());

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


    public void openPopup(MouseEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/CardboardLevel2.fxml"));
            Parent popupRoot = fxmlLoader.load();
            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL); // Blocca la finestra principale
            popupStage.setScene(new Scene(popupRoot));
            popupStage.showAndWait(); // Mostra la finestra e aspetta che venga chiusa
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onMessageReceived(Message message) {
        // Implementazione esistente
    }
}