package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.AcceptRewardRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetCurrentCardRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.UseDoubleCannonRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.UseShieldRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.AcceptRewardResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetCurrentCardResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.UseDoubleCannonResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.UseShieldResponse;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Paths;

public class PopupUseDoubleCannonController extends GUIController{
    @FXML
    private Button myButtonYes;
    @FXML
    private Button myButtonNo;

    private Stage stage;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    /**
     * Handles the response based on the user's action event originating from a button click.
     * Depending on whether the event source is `myButtonYes` or `myButtonNo`, it sends the corresponding
     * {@link UseDoubleCannonRequest} to the server using the {@link Client} instance, and processes
     * the {@link UseDoubleCannonResponse}. If the response is successful, the current stage is closed.
     * If the response indicates a failure for `myButtonYes`, logs the failure to the console.
     *
     * @param event the action event triggered by the user interaction with the UI components.
     *              It determines which button triggered the event, and correspondingly manages
     *              the server request and response.
     * @throws IOException if an I/O error occurs while sending the request to the server.
     */
    public void getResponse(ActionEvent event) throws IOException {
        Client client = getClient();

        if (event.getSource() == myButtonYes) {
            UseDoubleCannonResponse responseYes = (UseDoubleCannonResponse) client.sendRequest(new UseDoubleCannonRequest(true));
            if(responseYes.isOk()) {
                stage.close();
            }else{
                System.out.println("there is a problem with use DoubleCannon response");
            }
        } else if (event.getSource() == myButtonNo) {
            UseDoubleCannonResponse responseNo = (UseDoubleCannonResponse) client.sendRequest(new UseDoubleCannonRequest(false));
            if(responseNo.isOk()) {
                stage.close();
            }
        }
    }


    @Override
    public void onMessageReceived(Message message) {

    }
}
