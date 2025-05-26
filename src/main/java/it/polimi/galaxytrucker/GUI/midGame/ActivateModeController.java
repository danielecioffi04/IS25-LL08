package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.GUI.finalScores.FinalScoresController;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.EffectEndedMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.MidGameEndedMessage;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.*;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.GetMatchTypeRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.*;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.GetMatchTypeResponse;
import it.polimi.galaxytrucker.Utils.DegreeConverter;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;

public class ActivateModeController extends GUIController {
    @FXML
    private GridPane myGridPane1;
    @FXML
    private Group myGroupBobby;
    @FXML
    private Label myLabelModeDescription;
    @FXML
    private ImageView myImageDrawnCard;
    @FXML
    private ImageView myImageDashBoard;

    private String mode;
    private Stage stage;
    private Scene scene;
    private Parent root;

    public void setMode(String mode) {
        this.mode = mode;
    }

    public void initialize() {
        myGroupBobby.setTranslateX(0);
        myGroupBobby.setTranslateY(0);
        animationMoves(myGroupBobby);
    }

    public void postInitialize() throws IOException {
        setBoardImage();
        populateGridPane();
        setImageViewHandlers();
        retrieveCurrentCard();
    }

    private void setBoardImage() throws IOException {
        GetMatchTypeResponse getMatchTypeResponse = (GetMatchTypeResponse) getClient().sendRequest(new GetMatchTypeRequest());
        if(getMatchTypeResponse.getMatchType() == MatchType.LEARNING){
            Image image = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/cardboard-1.jpg"));
            myImageDashBoard.setImage(image);
        }
        else{
            Image image = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/cardboard-1b.jpg"));
            myImageDashBoard.setImage(image);
        }
    }

    private void retrieveCurrentCard() throws IOException {
        GetCurrentCardResponse getCurrentCardResponse = (GetCurrentCardResponse) getClient().sendRequest(new GetCurrentCardRequest());
        System.out.println("Current card: "+getCurrentCardResponse.getImage());
        if(getCurrentCardResponse.getImage() != null){
            setCurrentCard(getCurrentCardResponse.getImage());
        }
    }

    public void setCurrentCard(String imageName){
        if(imageName != null){
            URL imageUrl = getClass().getResource("/Images/Cards/"+imageName+ ".jpg");
            Image image = new Image(imageUrl.toExternalForm());
            myImageDrawnCard.setImage(image);
        }
    }

    public void setImageViewHandlers(){
        // Aggiunge un handler di click a tutte le ImageView nella GridPane in base alla mode settata
        System.out.println(mode);
        for (Node node : myGridPane1.getChildren()) {
            if (node instanceof ImageView) {
                if(mode.equals("Cannons")){
                    node.setOnMouseClicked(this::activateCannon);
                    myLabelModeDescription.setText("Hey trucker, it's time. \nActivate the ship's cannons. Let the others see what your firepower can do.");
                    myLabelModeDescription.setWrapText(true);
                }
                else if(mode.equals("Engines")){
                    node.setOnMouseClicked(this::activateEngine);
                    myLabelModeDescription.setText("Hey trucker, it's time. \nActivate the ship's engines and be prepared for liftoff.");
                    myLabelModeDescription.setWrapText(true);
                }
                else{
                    node.setOnMouseClicked(this::activateCannonOrEngine);
                    myLabelModeDescription.setText("Hey trucker, it's time. \nActivate the ship's cannons and engines. Let the others see what your ship can do.");
                    myLabelModeDescription.setWrapText(true);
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

        System.out.println("Cannon activation: "+activateDoubleCannonResponse);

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
            //e.printStackTrace();
        }

        if(activateDoubleEngineResponse.isOk()){
            target.setDisable(true);
            target.setOpacity(0.5);
        }
        else{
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

    public void switchToFinalScores() throws IOException {
        getClient().removeMessageListener(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/finalScores/FinalScores.fxml"));

        root = loader.load();
        FinalScoresController controller = loader.getController();
        controller.setClient(getClient());
        controller.postInitialize();

        stage = (Stage) (myImageDrawnCard.getScene().getWindow());
        scene = new Scene(root);
        if(stage != null){
            stage.setScene(scene);
            stage.show();
        }
    }

    void animationMoves (Node group) {
        TranslateTransition translate = new TranslateTransition();
        translate.setNode(group);
        translate.setDuration(Duration.millis(1500 ));
        translate.setCycleCount(1);
        translate.setByX(0);
        translate.setByY(-333);
        translate.setAutoReverse(false);
        translate.play();
    }

    @Override
    public void onMessageReceived(Message message) {
        if(message instanceof MidGameEndedMessage){
            Platform.runLater(()->{
                try {
                    switchToFinalScores();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof EffectEndedMessage){
            Platform.runLater(()->{
                System.err.println("Effect ended ma in wrong controller");
            });
        }
    }
}
