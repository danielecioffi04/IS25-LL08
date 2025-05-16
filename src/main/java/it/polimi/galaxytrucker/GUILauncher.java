package it.polimi.galaxytrucker;

import it.polimi.galaxytrucker.GUI.GUIController;
import it.polimi.galaxytrucker.GUI.menu.StartGameController;
import it.polimi.galaxytrucker.Network.Client.Client;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Scanner;

public class GUILauncher extends Application {
    private static String hostname;
    private static int port;

    @Override
    public void start(Stage stage) throws IOException {
        Scanner scanner = new Scanner(System.in);
        Client client = null;
        boolean connected = false;
        while(!connected){
            System.out.println("Insert server IP: ");
            System.out.print(">> ");
            String serverAddress = scanner.nextLine();
            System.out.println("Insert server port: ");
            System.out.print(">> ");
            int serverPort = scanner.nextInt();
            scanner.nextLine(); //consumes \n

            try {
                client = new Client(serverAddress, serverPort);
                connected = true;
                System.out.println("Succesfully connected!");
            } catch (Exception e) {
                System.out.println("An error occurred while trying to connect to the specified Server, check again and retry");
            }
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/menu/StartGame.fxml"));
        Parent root = loader.load();

        GUIController controller = loader.getController();
        controller.setClient(client);

        Scene sceneStartGame = new Scene(root);
        stage.setScene(sceneStartGame);

        stage.setResizable(false);

        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}