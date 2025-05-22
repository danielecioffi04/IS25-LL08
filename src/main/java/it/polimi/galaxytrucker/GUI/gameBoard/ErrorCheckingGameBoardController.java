package it.polimi.galaxytrucker.GUI.gameBoard;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.GUI.midGame.MidGameController;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Network.Client.Client;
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

    public void initialize (){
        setupDestroy();     // SETUP TO INITIALIZE ALL THE TILES, SO THEY CAN BE DESTROYED
    }


    public void postinItialize() throws IOException {
        setBoardImageView();
        populateGridPaneWithTiles();
        myLabelNumberOfTiles.setText(String.valueOf(numberOfRemovedTiles));
    }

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
    }
}
