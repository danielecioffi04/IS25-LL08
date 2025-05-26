package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetPositionsRequest;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetPositionsResponse;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class LearningCardBoardController extends GUIController {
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
     * Initializes the controller class. This method is automatically invoked after the
     * FXML file has been loaded and is marked with the @FXML annotation to allow interaction
     * between the FXML and the controller.
     *
     */
    @FXML
    private void initialize() {
        imageViews = Arrays.asList(
                myImage_1, myImage_2, myImage_3, myImage_4, myImage_5, myImage_6,
                myImage_7, myImage_8, myImage_9, myImage_10, myImage_11, myImage_12,
                myImage_13, myImage_14, myImage_15, myImage_16, myImage_17, myImage_18
        );
    }

    public void postInitialize() throws IOException {
        setPlayerPositions();
    }

    /**
     * Updates the positions of players' game pieces on the GUI based on the response
     * from the server. The player positions are obtained using a {@link GetPositionsRequest},
     * and the corresponding shuttle images are updated in the specified positions on the board.
     * Any previously displayed images in those positions are cleared before new positions are set.
     *
     * Additionally, updates the GUI to display the game pieces of players who have lost the game,
     * with each loser's shuttle displayed in a designated area on the interface.
     *
     * @throws IOException if an error occurs during communication with the server.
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
