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

    //metodo per la transizione
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        FadeTransition fade = new FadeTransition();
        fade.setNode(myImageGalaxyTrucker);
        fade.setDuration(Duration.millis(5000));
        //fade.setCycleCount(TranslateTransition.);
        fade.setInterpolator(Interpolator.LINEAR);    //per far ruotare l'immagine senza che la rotazione rallenti quando torna nella posizione iniziale
        fade.setFromValue(0);   //se voglio fare scomparire l'immagine setFromValue(1), se la voglio fare comparire setFromValue(0), e setToValue() è il valore complementare
        fade.setToValue(1);
        fade.play();


        animationMoves(myImageAstronaut1,0, 1);
        animationMoves(myImageAstronaut2,2000,-1);
        animationMoves(myImageAstronaut3,3000, 1);

    }

    void animationMoves (Node image, int delay, int direction){
        TranslateTransition translate = new TranslateTransition();
        translate.setNode(image);
        translate.setDuration(Duration.millis(13000+delay)); //per settare la durata della traslazione
        translate.setCycleCount(TranslateTransition.INDEFINITE); //quante volte si ripete la traslazione
        translate.setByX(1000*direction);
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
