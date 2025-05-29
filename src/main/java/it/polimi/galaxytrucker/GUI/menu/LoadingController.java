package it.polimi.galaxytrucker.GUI.menu;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.GUI.gameBoard.ErrorCheckingGameBoardController;
import it.polimi.galaxytrucker.GUI.gameBoard.GameBoardController;
import it.polimi.galaxytrucker.GUI.midGame.MidGameController;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.LobbyReadyMessage;
import it.polimi.galaxytrucker.Network.Messages.FixErrorsMessages.ErrorPhaseEndedMessage;
import it.polimi.galaxytrucker.Network.Messages.FixErrorsMessages.ErrorPhaseStartedMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import javafx.animation.Interpolator;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LoadingController extends GUIController implements Initializable {
    private Stage stage;
    private Scene scene;
    private Parent root;

    @FXML
    private ImageView myImageViewAstr1_1;

    @FXML
    private ImageView myImageViewAstr1_2;

    @FXML
    private ImageView myImageViewAstr2_1;

    @FXML
    private ImageView myImageViewAstr2_2;

    @FXML
    private ImageView myImageViewAstr3_1;

    @FXML
    private ImageView myImageViewAstr3_2;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        animationMoves(myImageViewAstr1_1,5000, 1, 0);
        animationMoves(myImageViewAstr1_2,2000,-1,-1);
        animationMoves(myImageViewAstr2_1,3000, -1,1);
        animationMoves(myImageViewAstr2_2,0, 1,-1);
        animationMoves(myImageViewAstr3_1,2000,-1,-1);
        animationMoves(myImageViewAstr3_2,5000, 1,1);

    }

    /**
     * Switches the application's current scene to the Game Board scene.
     *
     * This method performs the following operations:
     * 1. Removes the current instance of this controller as a message listener from the client.
     * 2. Loads the Game Board scene from the corresponding FXML file.
     * 3. Initializes the controller for the newly loaded scene and assigns the client to it.
     * 4. Calls the post-initialization method for the Game Board scene controller.
     * 5. Updates the application's stage and scene to display the new scene.
     *
     * @throws IOException if an error occurs during the loading of the FXML resource.
     */
    public void switchScene() throws IOException {
        getClient().removeMessageListener(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/gameBoard/GameBoard.fxml"));

        root = loader.load();
        GUIController controller = loader.getController();
        controller.setClient(getClient());
        ((GameBoardController) controller).postInitialize();

        try {
            stage = (Stage) myImageViewAstr1_2.getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (NullPointerException e) {

        }
    }

    /**
     * Switches the current scene of the application to the Error Checking Game Board scene.
     *
     * This method performs the following actions:
     * 1. Removes the current instance of this controller as a message listener from the client.
     * 2. Loads the Error Checking Game Board scene from the corresponding FXML file.
     * 3. Initializes the controller for the newly loaded scene and assigns the current client instance to it.
     * 4. Executes the post-initialization logic for the Error Checking Game Board controller, which includes
     *    setting up the game board and other components.
     * 5. Updates the application's stage and scene to display the Error Checking Game Board.
     *
     * @throws IOException if an error occurs while loading the FXML resource.
     */
    public void switchToFixErrors() throws IOException {
        getClient().removeMessageListener(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/gameBoard/ErrorCheckingGameBoard.fxml"));

        root = loader.load();
        GUIController controller = loader.getController();
        controller.setClient(getClient());
        ((ErrorCheckingGameBoardController) controller).postinItialize();

        stage = (Stage) (myImageViewAstr3_1.getScene().getWindow());
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Switches the current scene of the application to the Mid-Game scene.
     *
     * This method performs the following operations:
     * 1. Removes the current instance of this controller as a message listener from the client.
     * 2. Loads the Mid-Game scene from the corresponding FXML file.
     * 3. Initializes the controller for the newly loaded scene and assigns the current client instance to it.
     * 4. Executes the post-initialization logic for the Mid-Game controller.
     * 5. Updates the application's stage and scene to display the new Mid-Game scene.
     *
     * @throws IOException if an error occurs while loading the FXML resource.
     */
    public void switchToMidGame() throws IOException {
        getClient().removeMessageListener(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/midGame/MidGame.fxml"));

        root = loader.load();
        GUIController controller = loader.getController();
        controller.setClient(getClient());
        ((MidGameController) controller).postInitialize();

        stage = (Stage) (myImageViewAstr3_1.getScene().getWindow());
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    void animationMoves (Node image, int delay, int Xdirection, int Ydirection){
        TranslateTransition translate = new TranslateTransition();
        translate.setNode(image);
        translate.setDuration(Duration.millis(13000+delay));
        translate.setCycleCount(TranslateTransition.INDEFINITE);
        translate.setByX(1000*Xdirection);
        translate.setByY(1000*Ydirection);
        translate.setAutoReverse(true);
        translate.play();


        RotateTransition rotate = new RotateTransition();
        rotate.setNode(image);
        rotate.setDuration(Duration.millis(10000+delay));
        rotate.setCycleCount(TranslateTransition.INDEFINITE);
        rotate.setInterpolator(Interpolator.LINEAR);
        rotate.setByAngle(360);
        rotate.setAxis(Rotate.Z_AXIS);
        rotate.play();

    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    @Override
    public void onMessageReceived(Message message) {
        if(message instanceof LobbyReadyMessage){
            Platform.runLater(()->{
                try {
                    switchScene();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof DisconnectedMessage){
            Platform.runLater(()->{
                try {
                    handleDisconnection(root, (Stage) myImageViewAstr3_1.getScene().getWindow(), scene);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof ErrorPhaseStartedMessage){
            Platform.runLater(()->{
                try {
                    switchToFixErrors();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof ErrorPhaseEndedMessage){
            Platform.runLater(()->{
                try {
                    switchToMidGame();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        if(message instanceof DisconnectedMessage){
            Platform.runLater(()->{
                try {
                    handleDisconnection(root, (Stage) myImageViewAstr1_1.getScene().getWindow(), scene);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }
}
