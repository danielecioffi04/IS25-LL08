package it.polimi.galaxytrucker.GUI.midGame;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.GUI.finalScores.FinalScoresController;
import it.polimi.galaxytrucker.Model.Enums.Direction;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.*;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.*;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.GetMatchTypeRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.*;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.GetMatchTypeResponse;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Utils.DegreeConverter;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Optional;

public class MidGameController extends GUIController {
    @FXML
    private GridPane myGridPane1;
    @FXML
    private AnchorPane myAnchorPaneInfobox;
    @FXML
    private Label myLabelinfo;
    @FXML
    private ImageView myImageDrawnCard;
    @FXML
    private VBox myLeaderButtonsVBox;
    @FXML
    private ImageView myImageDashBoard;
    @FXML
    private ImageView myImageCardboard;
    @FXML
    private Label myDiceResultLabel;
    @FXML
    private Button myButtonApplyEffect;
    @FXML
    private Button myButtonShootMetheor;
    @FXML
    private Button myButtonDrawCard;
    @FXML
    private ImageView myImageDice1;
    @FXML
    private ImageView myImageDice2;
    @FXML
    private Group myDiceResultGroup;

    private MatchType matchType;

    private Stage stage;
    private Scene scene;
    private Parent root;

    public void initialize() {
        myAnchorPaneInfobox.setVisible(false);
    }

    public void postInitialize() throws IOException {
        setBoardImageAndCardboardView();
        populateGridPane();
        setupOutsideClickHandler();     // HANDLER FOR REMOVING INFOBOX WHEN CLICKED OUTSIDE THE GRIDPANE
        disableUnavailableButtons();    // Checks if player is leader and disables buttons
        retrieveCurrentCard();
    }

    public void setBoardImageAndCardboardView() {
        GetMatchTypeResponse getMatchTypeResponse = null;
        try {
            getMatchTypeResponse = (GetMatchTypeResponse) getClient().sendRequest(new GetMatchTypeRequest());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if(getMatchTypeResponse.getMatchType() == MatchType.LEARNING){
            matchType = MatchType.LEARNING;
            Image image = new Image(getClass().getResourceAsStream("/Images/GUIGameBoard/cardboard-1.jpg"));
            myImageDashBoard.setImage(image);

            Image image2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/cardboard-3.png"));
            myImageCardboard.setImage(image2);
        }
        else matchType = MatchType.LEVEL_TWO;
    }

    //------SHIP DRAWING--------//
    public void populateGridPane() throws IOException {
        Client client = getClient();
        GetBoardResponse response = (GetBoardResponse) client.sendRequest(new GetBoardRequest());
        myGridPane1.getChildren().clear();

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

        setupImageClickHandlers();
    }

    private void setupImageClickHandlers() {
        // Aggiunge un handler di click a tutte le ImageView nella GridPane
        for (Node node : myGridPane1.getChildren()) {
            if (node instanceof ImageView) {
                node.setOnMouseClicked(this::handleImageClick);
            }
        }
    }

    private void handleImageClick(MouseEvent event) {
        ImageView clickedImage = (ImageView) event.getSource();
        int col = GridPane.getColumnIndex(clickedImage);
        int row = GridPane.getRowIndex(clickedImage);

        final double OFFSET_X = 70;
        final double OFFSET_Y = 50;

        Bounds boundsInScene = clickedImage.localToScene(clickedImage.getBoundsInLocal());
        Point2D parentCoords = myAnchorPaneInfobox.getParent().sceneToLocal(
                boundsInScene.getMinX(), boundsInScene.getMinY());

        myAnchorPaneInfobox.setLayoutX(parentCoords.getX() + OFFSET_X);
        myAnchorPaneInfobox.setLayoutY(parentCoords.getY() + OFFSET_Y);

        myAnchorPaneInfobox.setVisible(true);
        try {
            updateInfoboxContent(row, col);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void updateInfoboxContent(int row,int col) throws IOException {
        GetTileInfosResponse getTileInfosResponse = (GetTileInfosResponse) getClient().sendRequest(new GetTileInfosRequest(row+5, col+4));
        System.out.println(getTileInfosResponse.getTitle());
        System.out.println(getTileInfosResponse.getBody());

        if(getTileInfosResponse.getTitle() == null) myLabelinfo.setText("No infos on this tile");
        else myLabelinfo.setText(getTileInfosResponse.getTitle()+"\n"+getTileInfosResponse.getBody());
    }

    private void setupOutsideClickHandler() {
        Platform.runLater(() -> {
            myGridPane1.getScene().addEventFilter(MouseEvent.MOUSE_PRESSED, event -> {
                Node target = (Node) event.getTarget();
                if (!isDescendant(myGridPane1, target) && !isDescendant(myAnchorPaneInfobox, target)) {
                    myAnchorPaneInfobox.setVisible(false);
                }
            });
        });
    }

    private boolean isDescendant(Node parent, Node target) {
        Node current = target;
        while (current != null) {
            if (current == parent) return true;
            current = current.getParent();
        }
        return false;
    }


    //--------DISABLE LEADER BUTTONS----------//
    private void disableUnavailableButtons() throws IOException {
        LeaderResponse leaderResponse = (LeaderResponse) getClient().sendRequest(new LeaderRequest());

        if(!leaderResponse.isLeader()) myLeaderButtonsVBox.setVisible(false);
        else{
            myLeaderButtonsVBox.setVisible(true);
        }
    }


    //--------SCENE SWITCHING--------------//
    public void switchToActivateMode(String mode) throws IOException {
        getClient().removeMessageListener(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/midGame/ActivateMode.fxml"));

        root = loader.load();
        GUIController controller = loader.getController();
        controller.setClient(getClient());
        ((ActivateModeController) controller).setMode(mode);
        ((ActivateModeController) controller).postInitialize();

        stage = (Stage) (myImageDrawnCard.getScene().getWindow());
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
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
        stage.setScene(scene);
        stage.show();
    }

    //-------DRAW CARD--------//
    public void drawCardOnClick(ActionEvent event) {
        DrawCardResponse drawCardResponse = null;
        try {
            drawCardResponse = (DrawCardResponse) getClient().sendRequest(new DrawCardRequest());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        myImageDrawnCard.setTranslateX(0);
        myImageDrawnCard.setTranslateY(0);

        animationMoves(myImageDrawnCard);
        setCurrentCard(drawCardResponse.getImage());
        myButtonApplyEffect.setDisable(false);
        myButtonDrawCard.setDisable(true);




    }

    void animationMoves (Node image) {
        TranslateTransition translate = new TranslateTransition();
        translate.setNode(image);
        translate.setDuration(Duration.millis(1500 ));
        translate.setCycleCount(1);
        translate.setByX(280);
        translate.setByY(0);
        translate.setAutoReverse(false);
        translate.play();
    }

    public void setCurrentCard(String imageName){
        if(imageName != null){
            URL imageUrl = getClass().getResource("/Images/Cards/"+imageName+ ".jpg");
            Image image = new Image(imageUrl.toExternalForm());
            myImageDrawnCard.setImage(image);
        }
    }

    //-----RETRIEVE CURRENT CARD-----//
    public void retrieveCurrentCard() throws IOException {
        GetCurrentCardResponse getCurrentCardResponse = (GetCurrentCardResponse) getClient().sendRequest(new GetCurrentCardRequest());
        System.out.println("Current card: "+getCurrentCardResponse.getImage());
        if(getCurrentCardResponse.getImage() != null){
            myImageDrawnCard.setTranslateX(0);
            myImageDrawnCard.setTranslateY(0);

            animationMoves(myImageDrawnCard);
            setCurrentCard(getCurrentCardResponse.getImage());
            myButtonDrawCard.setDisable(true);
        }
        else{
            myButtonDrawCard.setDisable(false);
        }
    }

    //-------APPLY EFFECT--------//
    public void applyEffectOnClick(ActionEvent event) throws IOException {
        ApplyEffectResponse applyEffectRequest = (ApplyEffectResponse) getClient().sendRequest(new ApplyEffectRequest(myImageDrawnCard.getImage().getUrl()));
        System.out.println(applyEffectRequest.isOk());
    }

    //-------APPLY EFFECT--------//
    public void shootMeteorOnClick(ActionEvent event) throws IOException {
        getClient().sendRequest(new ShootAsteroidRequest());
    }

    public void openPopup(MouseEvent event) {
        try {
            FXMLLoader fxmlLoader = null;

            if(matchType == MatchType.LEARNING) fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/CardboardLearning.fxml"));
            else fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/CardboardLevel2.fxml"));
            Parent popupRoot = fxmlLoader.load();

            CardboardLevel2Controller cardboardLevel2Controller;
            LearningCardBoardController learningCardBoardController;
            if(matchType == MatchType.LEVEL_TWO){
                cardboardLevel2Controller = fxmlLoader.getController();
                cardboardLevel2Controller.setClient(getClient());
                cardboardLevel2Controller.postInitialize();
            }
            else{
                learningCardBoardController = fxmlLoader.getController();
                learningCardBoardController.setClient(getClient());
                learningCardBoardController.postInitialize();
            }

            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL); // Blocca la finestra principale
            popupStage.setScene(new Scene(popupRoot));
            popupStage.showAndWait(); // Mostra la finestra e aspetta che venga chiusa
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void acceptRewardPopup() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/PopupAcceptReward.fxml"));
            Parent popupRoot = fxmlLoader.load();

            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setResizable(false);
            popupStage.setScene(new Scene(popupRoot));

            // Disable close window with the "X"
            popupStage.setOnCloseRequest(event -> {
                event.consume(); // don't close until I click on Yes or No Button
            });

            // get popup controller in order to get acces to the buttons
            PopupAcceptRewardController controller = fxmlLoader.getController();
            controller.setClient(getClient());
            controller.setStage(popupStage); // Pass the stage to controller

            popupStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void choosePlanetPopup(ArrayList<Integer> list) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/PopupChoosePlanet.fxml"));
            Parent popupRoot = fxmlLoader.load();

            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setResizable(false);
            popupStage.setScene(new Scene(popupRoot));

            // Disable close window with the "X"
            popupStage.setOnCloseRequest(event -> {
                event.consume();
            });

            PopupChoosePlanetController controller = fxmlLoader.getController();
            controller.setClient(getClient());
            ((PopupChoosePlanetController) controller).setListNumberOfPlanets(list);
            controller.setStage(popupStage);

            popupStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void useShieldPopup() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/PopupUseShield.fxml"));
            Parent popupRoot = fxmlLoader.load();

            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setResizable(false);
            popupStage.setScene(new Scene(popupRoot));

            popupStage.setOnCloseRequest(event -> {
                event.consume(); // don't close until I click on Yes or No Button
            });

            // get popup controller in order to get acces to the buttons
            PopupUseShieldController controller = fxmlLoader.getController();
            controller.setClient(getClient());
            controller.setStage(popupStage); // Pass the stage to controller

            popupStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void useDoubleCannonPopup() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/midGame/PopupUseDoubleCannon.fxml"));
            Parent popupRoot = fxmlLoader.load();

            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setResizable(false);
            popupStage.setScene(new Scene(popupRoot));

            popupStage.setOnCloseRequest(event -> {
                event.consume(); // don't close until I click on Yes or No Button
            });

            // get popup controller in order to get acces to the buttons
            PopupUseDoubleCannonController controller = fxmlLoader.getController();
            controller.setClient(getClient());
            controller.setStage(popupStage); // Pass the stage to controller

            popupStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setDiceResult(int result, Direction direction, boolean big){
        myDiceResultLabel.setText("Dice result: "+result + " Direction: "+direction + " Big: "+big);
        if (result == 2){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice1.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice1.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 3){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice1.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice2.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 4){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice2.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice2.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 5){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice1.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice4.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 6){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice3.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice3.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 7){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice1.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice6.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 8){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice4.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice4.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 9){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice3.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice6.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 10){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice5.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice5.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 11){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice5.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice6.png"));
            myImageDice2.setImage(imageDice2);
        }else if (result == 12){
            Image imageDice1 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice6.png"));
            myImageDice1.setImage(imageDice1);
            Image imageDice2 = new Image(getClass().getResourceAsStream("/Images/GUImidGame/Dice6.png"));
            myImageDice2.setImage(imageDice2);
        }
    }







    @Override
    public void onMessageReceived(Message message) {
        if(message instanceof NewCardDrawnMessage){
            // control on the leader: if you are the leader you don't need to update the mission card image, otherwise update the image
            Platform.runLater(()-> {
                Client client = getClient();
                LeaderResponse response_leader = null;
                try {
                    response_leader = (LeaderResponse) client.sendRequest(new LeaderRequest());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

                if(!response_leader.isLeader()){
                    myImageDrawnCard.setTranslateX(0);
                    myImageDrawnCard.setTranslateY(0);

                    animationMoves(myImageDrawnCard);
                    setCurrentCard(((NewCardDrawnMessage) message).getImage());

                }
            });
        }
        if(message instanceof LeaderUpdatedMessage){
            Platform.runLater(()-> {
                try {
                    disableUnavailableButtons();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof ChooseCannonsMessage){
            Platform.runLater(()->{
                try {
                    switchToActivateMode("Cannons");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof ChooseEngineMessage){
            Platform.runLater(()->{
                try {
                    switchToActivateMode("Engines");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof ChooseCannonsAndEnginesMessage){
            Platform.runLater(()->{
                try {
                    switchToActivateMode("CannonsEngines");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof RewardMessage){
            Platform.runLater(()->{
                acceptRewardPopup();
            });
        }
        if(message instanceof ChoosePlanetMessage){
            Platform.runLater(()->{
                choosePlanetPopup(((ChoosePlanetMessage) message).getAvailablePlanets());
            });
        }
        if(message instanceof UseShieldMessage){
            Platform.runLater(()->{
                useShieldPopup();
            });
        }
        if(message instanceof UseDoubleCannonMessage){
            Platform.runLater(()->{
                useDoubleCannonPopup();
            });
        }
        if(message instanceof DiceResultMessage){
            Platform.runLater(()->{
                myDiceResultGroup.setVisible(true);
                setDiceResult(((DiceResultMessage) message).getResult(), ((DiceResultMessage) message).getDirection(), ((DiceResultMessage) message).isBig());
            });
        }
        if(message instanceof ShipChangedMessage){
            Platform.runLater(()->{
                try {
                    populateGridPane();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof MeteorShootingPhaseStartedMessage){
            Platform.runLater(()->{
                System.out.println("Meteor shooting started message");
                myButtonApplyEffect.setDisable(true);
                myButtonShootMetheor.setVisible(true);
                myDiceResultGroup.setVisible(true);
            });
        }
        if(message instanceof MeteorShootingPhaseEndedMessage){
            Platform.runLater(()->{
                System.out.println("Meteor shooting ended message");
                myButtonShootMetheor.setVisible(false);
                myDiceResultGroup.setVisible(false);
            });
        }
        if(message instanceof EffectStartedMessage){
            Platform.runLater(()->{
                System.out.println("Effect started message");
                myButtonApplyEffect.setDisable(false);
            });
        }
        if(message instanceof EffectEndedMessage){
            Platform.runLater(()->{
                System.out.println("Effect ended message");
                myButtonDrawCard.setDisable(false);
                myButtonApplyEffect.setDisable(true);
            });
        }
        if(message instanceof DisconnectedMessage){
            Platform.runLater(()->{
                try {
                    handleDisconnection(root, (Stage) myLabelinfo.getScene().getWindow(), scene);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof MidGameEndedMessage){
            Platform.runLater(()->{
                try {
                    switchToFinalScores();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }
}