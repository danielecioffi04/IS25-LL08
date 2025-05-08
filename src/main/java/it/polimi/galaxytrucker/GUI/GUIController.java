package it.polimi.galaxytrucker.GUI;

import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.MessageListener;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public abstract class GUIController implements MessageListener {
    private Client client;

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
        client.addMessageListener(this);
    }

    public void handleDisconnection(Parent root, Stage stage, Scene scene) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/menu/Disconnection.fxml"));
        root = loader.load();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
