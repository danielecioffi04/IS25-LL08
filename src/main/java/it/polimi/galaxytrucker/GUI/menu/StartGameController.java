package it.polimi.galaxytrucker.GUI.menu;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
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

public class StartGameController extends GUIController implements Initializable {
    private Stage stage;
    private Scene scene;
    private Parent root;

    @FXML
    private ImageView myImageAstronaut1;

    @FXML
    private ImageView myImageAstronaut2;

    @FXML
    private ImageView myImageAstronaut3;

    @FXML
    private ImageView myImageGalaxyTrucker;

    /**
     * Handles the transition to a new game by loading the OptionMenu scene, setting up the controller,
     * and switching the current window's scene.
     *
     * @throws IOException if loading the FXML file for the new scene fails
     */
    public void handleNewGame(ActionEvent event) throws IOException {
        getClient().removeMessageListener(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/menu/OptionMenu.fxml"));
        root = loader.load();

        GUIController optionMenuController = loader.getController();
        optionMenuController.setClient(getClient());

        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Handles the transition to the JoinOptionMenu scene.
     * Removes the current object as a message listener from the client,
     * loads the JoinOptionMenu FXML file, sets up its controller, and switches the current stage's scene.
     *
     * @param event the ActionEvent triggered by the user interaction that initiates the transition.
     * @throws IOException if loading the JoinOptionMenu FXML file fails.
     */
    public void handleJoinGame(ActionEvent event) throws IOException {
        getClient().removeMessageListener(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/menu/JoinOptionMenu.fxml"));
        root = loader.load();

        GUIController optionMenuController = loader.getController();
        optionMenuController.setClient(getClient());

        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        FadeTransition fade = new FadeTransition();
        fade.setNode(myImageGalaxyTrucker);
        fade.setDuration(Duration.millis(5000));
        //fade.setCycleCount(TranslateTransition.);
        fade.setInterpolator(Interpolator.LINEAR);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();


        animationMoves(myImageAstronaut1,0, 1);
        animationMoves(myImageAstronaut2,2000,-1);
        animationMoves(myImageAstronaut3,3000, 1);

    }

    /**
     * Animates a given image node by applying both translation and rotation effects.
     *
     * @param image the Node object to be animated.
     * @param delay the delay in milliseconds added to the animation duration.
     * @param direction the direction of the translation; positive values move the image
     *                  to the right, and negative values move it to the left.
     */
    void animationMoves (Node image, int delay, int direction){
        TranslateTransition translate = new TranslateTransition();
        translate.setNode(image);
        translate.setDuration(Duration.millis(13000+delay));
        translate.setCycleCount(TranslateTransition.INDEFINITE);
        translate.setByX(1000*direction);
        translate.setAutoReverse(true);//per far tornare indietro
        translate.play(); //per attivare la translation


        RotateTransition rotate = new RotateTransition();
        rotate.setNode(image);
        rotate.setDuration(Duration.millis(10000+delay));
        rotate.setCycleCount(TranslateTransition.INDEFINITE);
        rotate.setInterpolator(Interpolator.LINEAR);
        rotate.setByAngle(360);
        rotate.setAxis(Rotate.Z_AXIS);
        rotate.play();

    }

    @Override
    public void onMessageReceived(Message message) {
        if(message instanceof DisconnectedMessage){
            Platform.runLater(()->{
                try {
                    handleDisconnection(root, (Stage) myImageAstronaut3.getScene().getWindow(), scene);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }
}
