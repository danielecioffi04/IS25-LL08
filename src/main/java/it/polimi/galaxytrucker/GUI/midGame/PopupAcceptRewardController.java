package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.AcceptRewardRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.AcceptRewardResponse;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class PopupAcceptRewardController extends GUIController{
    @FXML
    private Button myButtonYes;
    @FXML
    private Button myButtonNo;

    private Stage stage;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void getResponse(ActionEvent event){
        Client client = getClient();

        if(myButtonYes.isPressed()){
            AcceptRewardResponse response = (AcceptRewardResponse) client.sendRequest(new AcceptRewardRequest());


        }else{

        }
    }

    @Override
    public void onMessageReceived(Message message) {

    }
}
