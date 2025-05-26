package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetPositionsRequest;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetPositionsResponse;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CardboardLevel2Controller extends GUIController {
    @FXML private ImageView myImage_1;
    @FXML private ImageView myImage_2;
    @FXML private ImageView myImage_3;
    @FXML private ImageView myImage_4;
    @FXML private ImageView myImage_5;
    @FXML private ImageView myImage_6;
    @FXML private ImageView myImage_7;
    @FXML private ImageView myImage_8;
    @FXML private ImageView myImage_9;
    @FXML private ImageView myImage_10;
    @FXML private ImageView myImage_11;
    @FXML private ImageView myImage_12;
    @FXML private ImageView myImage_13;
    @FXML private ImageView myImage_14;
    @FXML private ImageView myImage_15;
    @FXML private ImageView myImage_16;
    @FXML private ImageView myImage_17;
    @FXML private ImageView myImage_18;
    @FXML private ImageView myImage_19;
    @FXML private ImageView myImage_20;
    @FXML private ImageView myImage_21;
    @FXML private ImageView myImage_22;
    @FXML private ImageView myImage_23;
    @FXML private ImageView myImage_24;
    private List<ImageView> imageViews;
    @FXML
    private ImageView myLoserRed;
    @FXML
    private ImageView myLoserGreen;
    @FXML
    private ImageView myLoserBlue;
    @FXML
    private ImageView myLoserYellow;

    /**
     * Initializes the CardboardLevel2Controller by aggregating a predefined set of
     * ImageView instances into a list. This method prepare the controller for
     * subsequent operations by populating the `imageViews` list.
     */
    @FXML
    private void initialize() {
        imageViews = Arrays.asList(
                myImage_1, myImage_2, myImage_3, myImage_4, myImage_5, myImage_6,
                myImage_7, myImage_8, myImage_9, myImage_10, myImage_11, myImage_12,
                myImage_13, myImage_14, myImage_15, myImage_16, myImage_17, myImage_18,
                myImage_19, myImage_20, myImage_21, myImage_22, myImage_23, myImage_24
        );
    }

    public void postInitialize() throws IOException {
        setPlayerPositions();
    }


    /**
     * Updates the visual representation of player positions and losers on the game board.
     * This method retrieves the latest player positions and losers from the server
     * via a `GetPositionsResponse`. It then clears any existing images from the board,
     * and assigns new images corresponding to the positions of each player based on their color.
     * Additionally, it marks players that are categorized as "losers" using specific visuals.
     *
     * @throws IOException if an error occurs during the server request or while accessing the image resources.
     */
    private void setPlayerPositions() throws IOException {
        GetPositionsResponse getPositionsResponse = (GetPositionsResponse) getClient().sendRequest(new GetPositionsRequest());

        imageViews.forEach((e)->{
            e.setImage(null);
        });


        getPositionsResponse.getPositions().forEach((k, v)->{
            System.out.println(k + " " + v);
            Color c = k;
            Image image = null;
            switch (c){
                case Color.RED:
                    image = new Image(getClass().getResourceAsStream("/Images/GUImidGame/red_shuttle.png"));
                    imageViews.get(v).setImage(image);
                    break;
                case Color.BLUE:
                    image = new Image(getClass().getResourceAsStream("/Images/GUImidGame/blue_shuttle.png"));
                    imageViews.get(v).setImage(image);
                    break;
                case Color.YELLOW:
                    image = new Image(getClass().getResourceAsStream("/Images/GUImidGame/yellow_shuttle.png"));
                    imageViews.get(v).setImage(image);
                    break;
                case Color.GREEN:
                    image = new Image(getClass().getResourceAsStream("/Images/GUImidGame/green_shuttle.png"));
                    imageViews.get(v).setImage(image);
                    break;
            }
        });

        for(Color c : getPositionsResponse.getLosers()){
            Image image = null;
            switch(c){
                case RED:
                    image = new Image(getClass().getResourceAsStream("/Images/GUImidGame/red_shuttle.png"));
                    myLoserRed.setImage(image);
                    break;

                case YELLOW:
                    image = new Image(getClass().getResourceAsStream("/Images/GUImidGame/yellow_shuttle.png"));
                    myLoserYellow.setImage(image);
                    break;

                case GREEN:
                    image = new Image(getClass().getResourceAsStream("/Images/GUImidGame/green_shuttle.png"));
                    myLoserGreen.setImage(image);
                    break;

                case BLUE:
                    image = new Image(getClass().getResourceAsStream("/Images/GUImidGame/blue_shuttle.png"));
                    myLoserBlue.setImage(image);
                    break;
            }
        }
    }

    @Override
    public void onMessageReceived(Message message) {

    }
}
