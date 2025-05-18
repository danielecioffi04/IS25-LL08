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
