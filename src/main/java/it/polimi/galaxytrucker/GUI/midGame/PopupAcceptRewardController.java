package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.AcceptRewardRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetCurrentCardRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.AcceptRewardResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetCurrentCardResponse;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Paths;

public class PopupAcceptRewardController extends GUIController{
    @FXML
    private Button myButtonYes;
    @FXML
    private Button myButtonNo;

    private Stage stage;

    /**
     * Sets the stage for the current controller.
     * @param stage the Stage instance to associate with the current controller
     */
    public void setStage(Stage stage) {
        this.stage = stage;
    }

    /**
     * Processes the user response based on the triggered button click event.
     * Sends a request to the server indicating the user's choice and handles the server's response.
     * Closes the current stage after processing.
     *
     * @param event the ActionEvent triggered by the user's interaction with the UI element.
     *              It is used to determine which button was clicked.
     * @throws IOException if an error occurs while sending the request to the server or receiving the response.
     */
    public void getResponse(ActionEvent event) throws IOException {
        Client client = getClient();

        if (event.getSource() == myButtonYes) {
            AcceptRewardResponse responseYes = (AcceptRewardResponse) client.sendRequest(new AcceptRewardRequest(true));
            System.out.println("testPopup: "+responseYes.isOk());
            stage.close();
        } else if (event.getSource() == myButtonNo) {
            AcceptRewardResponse responseNo = (AcceptRewardResponse) client.sendRequest(new AcceptRewardRequest(false));
            System.out.println("testPopup: "+responseNo.isOk());
            stage.close();
        }
    }


    @Override
    public void onMessageReceived(Message message) {

    }
}
