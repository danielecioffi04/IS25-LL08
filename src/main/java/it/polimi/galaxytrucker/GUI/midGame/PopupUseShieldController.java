package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.AcceptRewardRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetCurrentCardRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.UseShieldRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.AcceptRewardResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetCurrentCardResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.UseShieldResponse;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Paths;

public class PopupUseShieldController extends GUIController{
    @FXML
    private Button myButtonYes;
    @FXML
    private Button myButtonNo;

    private Stage stage;

    /**
     * Sets the stage for the controller.
     *
     * @param stage the {@link Stage} instance to be used by the controller
     */
    public void setStage(Stage stage) {
        this.stage = stage;
    }

    /**
     * Handles the user action event related to the shield usage popup.
     * Depending on the source of the event, the method sends a request to the server
     * either for using the shield or not using it.
     * If the response received from the server indicates success, the current stage is closed.
     *
     * @param event the action event triggered by user interaction with the popup buttons
     * @throws IOException if an I/O error occurs during the request-response communication with the server
     */
    public void getResponse(ActionEvent event) throws IOException {
        Client client = getClient();

        if (event.getSource() == myButtonYes) {
            UseShieldResponse responseYes = (UseShieldResponse) client.sendRequest(new UseShieldRequest(true));
            if(responseYes.isOk()) {
                stage.close();
            }else{
                System.out.println("there is a problem with use shield");
            }
        } else if (event.getSource() == myButtonNo) {
            UseShieldResponse responseNo = (UseShieldResponse) client.sendRequest(new UseShieldRequest(false));
            if(responseNo.isOk()) {
                stage.close();
            }
        }
    }


    @Override
    public void onMessageReceived(Message message) {

    }
}
