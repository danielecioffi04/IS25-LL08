package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.ActivateDoubleCannonRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.ActivateDoubleEngineRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.EndSelectionPhaseRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.GetBoardRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.ActivateDoubleCannonResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.ActivateDoubleEngineResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.EndSelectionPhaseResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.GetBoardResponse;
import it.polimi.galaxytrucker.Utils.DegreeConverter;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.IOException;

public class ActivateModeController extends GUIController {
    @FXML
    private GridPane myGridPane1;

    private String mode;
    private Stage stage;
    private Scene scene;
    private Parent root;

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

    public void activateCannon(MouseEvent event) {
        ImageView target = (ImageView) event.getSource();
        int row = GridPane.getRowIndex(target);
        int col = GridPane.getColumnIndex(target);
        ActivateDoubleCannonResponse activateDoubleCannonResponse = null;
        try {
            activateDoubleCannonResponse = (ActivateDoubleCannonResponse) getClient().sendRequest(new ActivateDoubleCannonRequest(row+5, col+4));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if(activateDoubleCannonResponse.isOk()){
            target.setDisable(true);
            target.setOpacity(0.5);
        }

    }

    public void activateEngine(MouseEvent event) {
        ImageView target = (ImageView) event.getSource();
        int row = GridPane.getRowIndex(target);
        int col = GridPane.getColumnIndex(target);
        ActivateDoubleEngineResponse activateDoubleEngineResponse = null;
        try {
            activateDoubleEngineResponse = (ActivateDoubleEngineResponse) getClient().sendRequest(new ActivateDoubleEngineRequest(row+5, col+4));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if(activateDoubleEngineResponse.isOk()){
            target.setDisable(true);
            target.setOpacity(0.5);
        }

    }

    public void activateCannonOrEngine(MouseEvent event) {
        ImageView target = (ImageView) event.getSource();
        int row = GridPane.getRowIndex(target);
        int col = GridPane.getColumnIndex(target);
        ActivateDoubleEngineResponse activateDoubleEngineResponse = null;
        try {
            activateDoubleEngineResponse = (ActivateDoubleEngineResponse) getClient().sendRequest(new ActivateDoubleEngineRequest(row+5, col+4));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if(activateDoubleEngineResponse.isOk()) target.setDisable(true);
        else{
            ActivateDoubleCannonResponse activateDoubleCannonResponse = null;
            try {
                activateDoubleCannonResponse = (ActivateDoubleCannonResponse) getClient().sendRequest(new ActivateDoubleCannonRequest(row+5, col+4));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            if(activateDoubleCannonResponse.isOk()) target.setDisable(true);
        }
    }

    public void populateGridPane() throws IOException {
        Client client = getClient();
        GetBoardResponse response = (GetBoardResponse) client.sendRequest(new GetBoardRequest());

        for (int row = 5; row < 10;  row++){
            for (int col = 4; col < 11;  col++){
                if(response.getTiles()[row][col] != null){
                    Image image = new Image(getClass().getResourceAsStream(response.getTiles()[row][col].getImage() + ".jpg"));
                    ImageView imageView = new ImageView(image);
                    imageView.setFitWidth(95);
                    imageView.setFitHeight(95);
                    imageView.setRotate(DegreeConverter.invert(response.getTiles()[row][col].getRotation()));
                    myGridPane1.add(imageView,(col-4),(row-5));
                }
            }
        }
    }

    public void handleNextButton (ActionEvent event) throws IOException {
        Client client = getClient();
        EndSelectionPhaseResponse response = (EndSelectionPhaseResponse) client.sendRequest(new EndSelectionPhaseRequest());

        if(response.isOk()){
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/midGame/MidGame.fxml"));

            root = loader.load();
            GUIController controller = loader.getController();
            controller.setClient(getClient());
            ((MidGameController) controller).postInitialize();

            stage = (Stage) (myGridPane1.getScene().getWindow());
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }else {
            System.out.println("Can't go back to midGame");
        }
    }

    @Override
    public void onMessageReceived(Message message) {
        
    }
}
