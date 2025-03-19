package it.polimi.galaxytrucker.client.gui;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class GUIMainMenuController {
    private Stage stage;
    private Scene scene;
    private Parent root;

    private int players = 0;
    private String flightChoice = "";
    private String username = "";
    private String colorChoice = "";

    private static LobbyInfo lobbyInfo;
    private static String[] scenes;
    private static int currentScene = 0;

    public GUIMainMenuController(){
        if(scenes == null){
            lobbyInfo = new LobbyInfo();
            scenes = new String[6];
            scenes[0] = "StartGame.fxml";
            scenes[1] = "NumberOfPlayers.fxml";
            scenes[2] = "FlightMode.fxml";
            scenes[3] = "Username.fxml";
            scenes[4] = "Color.fxml";
            scenes[5] = "Loading.fxml";
        }
    }

    public void sceneSwitcher(ActionEvent event) throws IOException {
        Button button = (Button)event.getSource();
        if(button.getText().equals("Next") || button.getText().equals("NEW GAME")){
            currentScene++;
        }
        else if(button.getText().equals("Back")) currentScene--;
        switchToScene(event, scenes[currentScene]);
    }

    //METHODS TO SWITCH TO ANOTHER SCENE
    public void switchToScene(ActionEvent event, String fxmlFile) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/it/polimi/galaxytrucker/fxml/"+fxmlFile));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


    //SETTER AND GETTER
    //SET number of players
    public void setNumberOfPlayers(ActionEvent event) throws IOException{
        Button button = (Button) event.getSource();     //get the object that has generated the event
        String text = button.getText();     //text from the button
        this.players = Integer.parseInt(text);
        lobbyInfo.setPlayers(this.players);
    }

    //GET number of players
    public int getNumberOfPlayers(){
        return this.players;
    }

    //SET flight choice
    public void setFlightChoice(ActionEvent event) throws IOException{
        Button button = (Button) event.getSource();
        this.flightChoice= button.getText();
        lobbyInfo.setFlightChoice(this.flightChoice);
    }

    //GET flight choice
    public String getFlightChoice(){
        return this.flightChoice;
    }

    //SET the username
    public void setUsername(ActionEvent event) throws IOException{
        TextField textField = (TextField) event.getSource();
        this.username = textField.getText();
        lobbyInfo.setUsername(this.username);
    }

    //GET username
    public String getUsername (){
        return this.username;
    }

    //SET the color
    public void setColorChoice(ActionEvent event)throws IOException{
        Button button = (Button) event.getSource();
        this.colorChoice= button.getText();
        lobbyInfo.setColorChoice(this.colorChoice);
    }

    //GET color
    public String getColorChoice(){
        return this.colorChoice;
    }

    //METHODS FOR NEXT'S BUTTONS
    //in order to switch to the next scene we have to choose one of the options;
    // if it's not so, and we try to push the next's button, we have an error displayed
    //ALERT IF YOU CLICK THE NEXT BUTTON BEFORE MAKING A CHOICE
    public void showAlert (String message){
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("ERROR");
        alert.setHeaderText("Error with the next button");
        alert.setContentText(message);
        alert.showAndWait();
    }


    //1. NumberOfPlayers to FlightMode
    public void nextNumberOfPlayers (ActionEvent event) throws IOException {
        if(getNumberOfPlayers() != 0){
            sceneSwitcher(event);
            System.out.println("number of players:" + getNumberOfPlayers());
        }else{
            showAlert("You can't go on if you don't choose the number of players");
        }
    }

    //2. FlightMode to Username
    public void nextFlightMode (ActionEvent event) throws IOException {
        if(!(getFlightChoice().isEmpty())){
            sceneSwitcher(event);
            System.out.println("flight mode:" + getFlightChoice());
        }else{
            showAlert("You can't go on if you don't choose the flight mode");
        }
    }

    //3. Username to Color
    public void nextUsername (ActionEvent event) throws IOException {
        if(!(getUsername().isEmpty())){
            sceneSwitcher(event);
            System.out.println("username:" + getUsername());
        }else{
            showAlert("You can't go on if you don't choose your username;\n Remember to tap enter, when you have made your choice.");
        }
    }

    //4.Color to Loading
    public void nextColor (ActionEvent event) throws IOException {
        if(!(getColorChoice().isEmpty())){
            sceneSwitcher(event);
            System.out.println(lobbyInfo.toString());
        }else{
            showAlert("You can't go on if you don't choose your color.");
        }
    }






}
