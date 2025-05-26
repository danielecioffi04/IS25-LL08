package it.polimi.galaxytrucker.GUI.finalScores;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.EndGameRequests.GetPlayersCreditsRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetBoardRequest;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.EndGameResponses.GetPlayersCreditsResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetBoardResponse;
import it.polimi.galaxytrucker.Utils.DegreeConverter;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.IOException;

public class FinalScoresController extends GUIController {
    @FXML
    private Label myLabelPlayer0;
    @FXML
    private Label myLabelPlayer1;
    @FXML
    private Label myLabelPlayer2;
    @FXML
    private Label myLabelPlayer3;
    @FXML
    private Label myLabel00;
    @FXML
    private Label myLabel01;
    @FXML
    private Label myLabel02;
    @FXML
    private Label myLabel03;
    @FXML
    private Label myLabel04;
    @FXML
    private Label myLabel10;
    @FXML
    private Label myLabel11;
    @FXML
    private Label myLabel12;
    @FXML
    private Label myLabel13;
    @FXML
    private Label myLabel14;
    @FXML
    private Label myLabel20;
    @FXML
    private Label myLabel21;
    @FXML
    private Label myLabel22;
    @FXML
    private Label myLabel23;
    @FXML
    private Label myLabel24;
    @FXML
    private Label myLabel30;
    @FXML
    private Label myLabel31;
    @FXML
    private Label myLabel32;
    @FXML
    private Label myLabel33;
    @FXML
    private Label myLabel34;
    @FXML
    private Label myLabel05;
    @FXML
    private Label myLabel15;
    @FXML
    private Label myLabel25;
    @FXML
    private Label myLabel35;


    /**
     * Initializes the final scores screen by populating the scores of the players.
     *
     * This method is responsible for invoking `populatePlayersScores`, which retrieves
     * player-related data such as names, scores from various components, and totals, and then
     * updates the UI labels accordingly.
     *
     * @throws IOException If an error occurs during the retrieval of player scores or updating the UI.
     */
    public void postInitialize() throws IOException {
        populatePlayersScores();
    }


    /**
     * Updates the UI with player scores and details based on data retrieved from the server.
     *
     * This method fetches player scores, such as position points, sales of goods, card points,
     * best-looking ship points, and components lost, using a server request. It calculates the
     * total score for each player, subtracting the number of lost components from the sum of
     * the other scores. The player names and their respective scores are then displayed in the
     * appropriate labels of the UI.
     *
     * @throws IOException If a communication error occurs during the fetch of player data from the server.
     */
    public void populatePlayersScores() throws IOException {
        Client client = getClient();
        GetPlayersCreditsResponse response = (GetPlayersCreditsResponse) client.sendRequest(new GetPlayersCreditsRequest());
//        myGridPanePoints.getChildren().clear();

        for (int i = 0; i < response.getPlayerNames().length;  i++){
            int numberOfLostComponents = response.getLostComponents()[i];
            int positionPoints = response.getPositionPoints()[i];
            double salesOfGoods = response.getSaleOfGoods()[i];
            int bestLookingShipPoints = response.getBestLookingShipPoints()[i];
            int cardPoints = response.getCardPoints()[i];
            double totalScore =  positionPoints - numberOfLostComponents + salesOfGoods + bestLookingShipPoints + cardPoints;
            if(i == 0){
                myLabelPlayer0.setText(response.getPlayerNames()[i]);
                myLabel00.setText(String.valueOf(numberOfLostComponents));
                myLabel01.setText(String.valueOf(positionPoints));
                myLabel02.setText(String.valueOf(salesOfGoods));
                myLabel03.setText(String.valueOf(bestLookingShipPoints));
                myLabel04.setText(String.valueOf(cardPoints));
                myLabel05.setText(String.valueOf(totalScore));
            }else if ( i == 1){
                myLabelPlayer1.setText(response.getPlayerNames()[i]);
                myLabel10.setText(String.valueOf(numberOfLostComponents));
                myLabel11.setText(String.valueOf(positionPoints));
                myLabel12.setText(String.valueOf(salesOfGoods));
                myLabel13.setText(String.valueOf(bestLookingShipPoints));
                myLabel14.setText(String.valueOf(cardPoints));
                myLabel15.setText(String.valueOf(totalScore));
            }else if ( i == 2){
                myLabelPlayer2.setText(response.getPlayerNames()[i]);
                myLabel20.setText(String.valueOf(numberOfLostComponents));
                myLabel21.setText(String.valueOf(positionPoints));
                myLabel22.setText(String.valueOf(salesOfGoods));
                myLabel23.setText(String.valueOf(bestLookingShipPoints));
                myLabel24.setText(String.valueOf(cardPoints));
                myLabel25.setText(String.valueOf(totalScore));
            }else if ( i == 3){
                myLabelPlayer3.setText(response.getPlayerNames()[i]);
                myLabel30.setText(String.valueOf(numberOfLostComponents));
                myLabel31.setText(String.valueOf(positionPoints));
                myLabel32.setText(String.valueOf(salesOfGoods));
                myLabel33.setText(String.valueOf(bestLookingShipPoints));
                myLabel34.setText(String.valueOf(cardPoints));
                myLabel35.setText(String.valueOf(totalScore));
            }

        }
    }

    @Override
    public void onMessageReceived(Message message) {

    }
}
