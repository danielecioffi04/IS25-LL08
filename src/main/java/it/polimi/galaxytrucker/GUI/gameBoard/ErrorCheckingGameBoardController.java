package it.polimi.galaxytrucker.GUI.gameBoard;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.FixErrorsRequests.RemoveTileRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetBoardRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.DrawTileRequest;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.FixErrorsResponses.RemoveTileResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetBoardResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.DrawTileResponse;
import it.polimi.galaxytrucker.Utils.DegreeConverter;
import javafx.application.Platform;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.util.Pair;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ErrorCheckingGameBoardController extends GUIController {

    @FXML
    private GridPane myGridPane1;

    public void initialize (){
        setupDestroy();     // SETUP TO INITIALIZE ALL THE TILES, SO THEY CAN BE DESTROYED
    }


    public void postinItialize() throws IOException {
        populateGridPaneWithTiles();
    }

    public void populateGridPaneWithTiles() throws IOException {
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
            System.out.println(response.isOk());

            if(response.isOk()){
                clickedTile.setImage(null);
                clickedTile.setRotate(0);
            }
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


    @Override
    public void onMessageReceived(Message message) {

    }
}
