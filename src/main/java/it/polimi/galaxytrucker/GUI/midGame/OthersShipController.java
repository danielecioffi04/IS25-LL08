package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetAllBoardsRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetBoardRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.GetMatchTypeRequest;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetAllBoardsResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetBoardResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.GetMatchTypeResponse;
import it.polimi.galaxytrucker.Utils.DegreeConverter;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

import java.io.IOException;

public class OthersShipController extends GUIController {

    @FXML
    private ImageView myImage0;
    @FXML
    private ImageView myImage1;
    @FXML
    private ImageView myImage2;
    @FXML
    private GridPane myGridPane0_1;
    @FXML
    private GridPane myGridPane1_1;
    @FXML
    private GridPane myGridPane2_1;

    public void postInitialize() throws IOException {
        setPlayersShip();
        System.out.println("POST INITIALIZE COMPLETE!");
    }

    public void setPlayersShip() throws IOException {
        Client client = getClient();
        GetAllBoardsResponse response = (GetAllBoardsResponse) client.sendRequest(new GetAllBoardsRequest());
        myGridPane0_1.getChildren().clear();
        myGridPane1_1.getChildren().clear();
        myGridPane2_1.getChildren().clear();

        if(response.getMatchType() == MatchType.LEARNING){
            Image image = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/cardboard-1.jpg"));
            myImage0.setImage(image);
            myImage1.setImage(image);
            myImage2.setImage(image);
        }
        else{
            Image image = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/cardboard-1b.jpg"));
            myImage0.setImage(image);
            myImage1.setImage(image);
            myImage2.setImage(image);
        }

        GridPane gridpane = new GridPane();

        for (int i = 0; i < response.getBoards().size();  i++) {
            if( i ==0 ){
                gridpane = myGridPane0_1;
            }else if (i == 1){
                gridpane = myGridPane1_1;
            }else if (i == 2){
                gridpane = myGridPane2_1;
            }

            for (int row = 5; row < 10; row++) {
                for (int col = 4; col < 11; col++) {
                    if (response.getBoards().get(i)[row][col] != null) {
                        Image image = new Image(getClass().getResourceAsStream(response.getBoards().get(i)[row][col].getImage() + ".jpg"));
                        ImageView imageView = new ImageView(image);
                        imageView.setFitWidth(52);
                        imageView.setFitHeight(52);
                        imageView.setRotate(DegreeConverter.invert(response.getBoards().get(i)[row][col].getRotation()));
                        gridpane.add(imageView, (col - 4), (row - 5));
                    }
                }
            }
        }

    }

    @Override
    public void onMessageReceived(Message message) {

    }
}
