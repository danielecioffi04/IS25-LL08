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

    /**
     * Sets the stage for the popup controller.
     *
     * @param stage The Stage object to be set, representing the current popup window.
     */
    public void setStage(Stage stage) {
        this.stage = stage;
    }

    /**
     * Sets the list of numbers corresponding to planets and updates the visibility
     * of UI components based on the provided list.
     *
     * @param list An ArrayList of Integer objects representing the indices of planets
     *             to be displayed in the UI.
     */
    public void setListNumberOfPlanets(ArrayList<Integer> list){
        this.listNumberOfPlanets = list;
        setPlanetVisibility();
    }

    /**
     * Initializes the state of the UI components for the popup.
     *
     * This method is responsible for setting the visibility of the
     * "myLabelAlreadyChoosen" label to false, ensuring it is hidden
     * when the popup is initialized. This prepares the UI for further
     * interactions and updates based on user input or other logic.
     */
    public void initialize(){
        myLabelAlreadyChoosen.setVisible(false);
    }

    /**
     * Updates the visibility of UI buttons based on the content of the provided list of planet indices.
     *
     * This method manipulates the visibility state of specific buttons (`myButton_1`, `myButton_2`,
     * `myButton_3`, `myButton_4`, `myButton_none`) based on the integers provided in the `listNumberOfPlanets`.
     * For indices 0, 1, 2, and 3, their corresponding buttons become visible, while all other buttons
     * are initially hidden. Additionally, `myButton_none` is set to visible by default.
     *
     */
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


    /**
     * Processes the action event triggered when a button is clicked to handle a planet selection or no selection.
     *
     * Depending on the source of the event, it sends a request to the client to select a planet or indicate no selection.
     * If the request is successful, it closes the popup stage and hides the "already chosen" label.
     * Otherwise, it updates the UI to indicate an error or displays an error message in the console.
     *
     * @param event The ActionEvent triggered by a UI interaction (e.g., button click).
     * @throws IOException If there's an issue while sending the request to the client.
     */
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
