package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.ChoosePlanetRequest;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.ChoosePlanetResponse;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class PopupChoosePlanetController extends GUIController {
    @FXML
    private Button myButton_1;
    @FXML
    private Button myButton_2;
    @FXML
    private Button myButton_3;
    @FXML
    private Button myButton_4;
    @FXML
    private Label myLabelAlreadyChoosen;
    @FXML
    private Button myButton_none;

    private Stage stage;
    private ArrayList<Integer> listNumberOfPlanets;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setListNumberOfPlanets(ArrayList<Integer> list){
        this.listNumberOfPlanets = list;
        setPlanetVisibility();
    }

    public void initialize(){
        myLabelAlreadyChoosen.setVisible(false);
    }

    // set clickable number (default = 4; if array's size <4, set not visible botton 4 )
    public void setPlanetVisibility(){
        int size = listNumberOfPlanets.size();
        myButton_1.setVisible(false);
        myButton_2.setVisible(false);
        myButton_3.setVisible(false);
        myButton_4.setVisible(false);
        myButton_none.setVisible(false);
        for(Integer x : listNumberOfPlanets){
            switch(x){
                case 0:
                    myButton_1.setVisible(true);
                    break;
                case 1:
                    myButton_2.setVisible(true);
                    break;
                case 2:
                    myButton_3.setVisible(true);
                    break;
                case 3:
                    myButton_4.setVisible(true);
                    break;

            }
        }
        myButton_none.setVisible(true);

    }


    public void getResponse(ActionEvent event) throws IOException {
        Client client = getClient();
        if (event.getSource() == myButton_1) {
            ChoosePlanetResponse response_free = (ChoosePlanetResponse) client.sendRequest(new ChoosePlanetRequest(0));
            if(response_free.isOk()) {
                myLabelAlreadyChoosen.setVisible(false);
                stage.close();
            }else {
                myLabelAlreadyChoosen.setVisible(true);
            }
        } else if (event.getSource() == myButton_2) {
            ChoosePlanetResponse response_free = (ChoosePlanetResponse) client.sendRequest(new ChoosePlanetRequest(1));
            if(response_free.isOk()) {
                myLabelAlreadyChoosen.setVisible(false);
                stage.close();
            }else {
                myLabelAlreadyChoosen.setVisible(true);
            }
        }else if (event.getSource() == myButton_3) {
            ChoosePlanetResponse response_free = (ChoosePlanetResponse) client.sendRequest(new ChoosePlanetRequest(2));
            if(response_free.isOk()) {
                myLabelAlreadyChoosen.setVisible(false);
                stage.close();
            }else {
                myLabelAlreadyChoosen.setVisible(true);
            }
        }else if (event.getSource() == myButton_4) {
            ChoosePlanetResponse response_free = (ChoosePlanetResponse) client.sendRequest(new ChoosePlanetRequest(3));
            if(response_free.isOk()) {
                myLabelAlreadyChoosen.setVisible(false);
                stage.close();
            }else {
                myLabelAlreadyChoosen.setVisible(true);
            }
        }else if (event.getSource() == myButton_none){
            ChoosePlanetResponse response_free = (ChoosePlanetResponse) client.sendRequest(new ChoosePlanetRequest(-2));
            if(response_free.isOk()) {
                myLabelAlreadyChoosen.setVisible(false);
                stage.close();
            }else {
                System.out.println("error on closing popup");
            }

        }



    }




    @Override
    public void onMessageReceived(Message message) {

    }
}
