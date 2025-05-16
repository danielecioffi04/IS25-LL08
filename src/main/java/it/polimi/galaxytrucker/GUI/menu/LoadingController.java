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
import javafx.animation.*;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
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
        translate.setDuration(Duration.millis(13000+delay)); //per settare la durata della traslazione
        translate.setCycleCount(TranslateTransition.INDEFINITE); //quante volte si ripete la traslazione
        translate.setByX(1000*Xdirection);
        translate.setByY(1000*Ydirection);
        translate.setAutoReverse(true);//per far tornare indietro
        translate.play(); //per attivare la translation


        RotateTransition rotate = new RotateTransition();
        rotate.setNode(image);
        rotate.setDuration(Duration.millis(10000+delay));
        rotate.setCycleCount(TranslateTransition.INDEFINITE);
        rotate.setInterpolator(Interpolator.LINEAR);    //per far ruotare l'immagine senza che la rotazione rallenti quando torna nella posizione iniziale
        rotate.setByAngle(360);  //quanto faccio ruotare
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
    }
}
