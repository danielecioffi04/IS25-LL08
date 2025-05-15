package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetBoardRequest;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetBoardResponse;
import it.polimi.galaxytrucker.Utils.DegreeConverter;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

import java.io.IOException;

public class ActivateModeController extends GUIController {
    @FXML
    private GridPane myGridPane1;

    private String mode;

    public void setMode(String mode) {
        this.mode = mode;
    }

    public void postInitialize() throws IOException {
        populateGridPane();
        setImageViewHandlers();
    }

    public void setImageViewHandlers(){
        // Aggiunge un handler di click a tutte le ImageView nella GridPane in base alla mode settata
        for (Node node : myGridPane1.getChildren()) {
            if (node instanceof ImageView) {
                if(mode.equals("Cannons")){
                    node.setOnMouseClicked(this::activateCannon);
                }
                else if(mode.equals("Engines")){
                    node.setOnMouseClicked(this::activateEngine);
                }
                else{
                    node.setOnMouseClicked(this::activateCannonOrEngine);
                }
            }
        }
    }

    public void activateCannon(MouseEvent event){

    }

    public void activateEngine(MouseEvent event){

    }

    public void activateCannonOrEngine(MouseEvent event){

    }

    public void populateGridPane() throws IOException {
        Client client = getClient();
        GetBoardResponse response = (GetBoardResponse) client.sendRequest(new GetBoardRequest());

        for (int row = 5; row < 10;  row++){
            for (int col = 4; col < 11;  col++){
                if(response.getTiles()[row][col] != null){
                    Image image = new Image(getClass().getResourceAsStream(response.getTiles()[row][col].getImage() + ".jpg"));
                    ImageView imageView = new ImageView(image);
                    imageView.setFitWidth(100);
                    imageView.setFitHeight(100);
                    imageView.setRotate(DegreeConverter.invert(response.getTiles()[row][col].getRotation()));
                    myGridPane1.add(imageView,(col-4),(row-5));
                }
            }
        }
    }

    @Override
    public void onMessageReceived(Message message) {

    }
}
