package it.polimi.galaxytrucker.CLI.MainMenu;

import it.polimi.galaxytrucker.GUI.menu.LobbyInfo;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.LobbyReadyMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.JoinGameRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.JoinGameResponse;
import it.polimi.galaxytrucker.Network.Responses.Utils.JoinGameResponseCause;
import it.polimi.galaxytrucker.CLI.ASCII_ART.*;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.InputMismatchException;

public class MainMenuController extends CLIController{
    AsciiArtCentering asciiArtCentering = new AsciiArtCentering();
    ASCIIStrings asciiStrings = new ASCIIStrings();

    public MainMenuController(Client client) {
        super(client);
    }

    @Override
    public void drawInterface() throws InterruptedException, IOException {
        //Pulisci terminale
        clearConsole();
        asciiArtCentering.drawAscii(asciiStrings.getJoiningGame(), AnsiColors.GREEN);
        boolean ok = false;
        while(!ok) {
            System.out.println("Select an option");
            System.out.println("1. Create new game");
            System.out.println("2. Join game");
            System.out.print(">> ");

            int choice = 0;
            try {
                choice = getScanner().nextInt();
            } catch (InputMismatchException e) {
                System.out.println("ERROR - Insert an int number");
                System.out.println();
            }

            getScanner().nextLine();

            switch (choice) {
                case 1:
                    createNewGame();
                    ok = true;
                    break;

                case 2:
                    joinGame();
                    ok = true;
                    break;

                default:
                    System.out.println("Invalid choice");
                    System.out.println();
            }
        }

    }

    public void createNewGame() throws InterruptedException, IOException {
        clearConsole();
        System.out.println("Creating new game...");
        System.out.println();

        int players = selectNumberOfPlayers();

        clearConsole();

        String flightType = selectFlightType();

        clearConsole();

        System.out.println("Insert username");
        System.out.print(">> ");
        String username = getScanner().nextLine();

        clearConsole();

        String color = selectColor();

        clearConsole();

        LobbyInfo lobbyInfo = new LobbyInfo(players, flightType, username, color);

        CreateGameResponse createGameResponse = (CreateGameResponse) getClient().sendRequest(new CreateGameRequest(lobbyInfo));
        if(!createGameResponse.isOk()) System.out.println("ERROR - a game already exists");
        else{
            System.out.println("Successfully created a new game");
        }
    }

    private int selectNumberOfPlayers() {
        int players = 0;

        while(players < 2 || players > 4){
            System.out.println("Number of players? (2-4)");
            System.out.println(">> ");
            try{
                players = getScanner().nextInt();
            }
            catch(InputMismatchException e){
                System.out.println("ERROR - Insert an int number");
                System.out.println();
            }
            getScanner().nextLine();

            if(players < 2 || players > 4){
                System.out.println();
                System.out.println("Invalid number of players");
                System.out.println();
            }
        }

        return players;
    }

    private String selectFlightType() {
        String flightType = null;

        while(flightType == null){
            System.out.println("Select a flight type");
            System.out.println("1. level two");
            System.out.println("2. learning");
            System.out.print(">> ");
            int choice = 0;
            try{
                choice = getScanner().nextInt();
            }
            catch(InputMismatchException e){
                System.out.println("ERROR - Insert an int number");
                System.out.println();
            }
            getScanner().nextLine();

            switch (choice){
                case 1:
                    flightType = "level two";
                    break;

                case 2:
                    flightType = "learning";
                    break;

                default:
                    System.out.println("Invalid choice");
                    System.out.println();
            }
        }

        return flightType;
    }

    public void joinGame() throws InterruptedException, IOException {
        clearConsole();
        System.out.println("Joining game...");
        System.out.println("Insert username");
        System.out.print(">> ");
        String username = getScanner().nextLine();

        Color color = null;

        while(color == null){
            System.out.println("Select Color");
            System.out.println("1. Red");
            System.out.println("2. Yellow");
            System.out.println("3. Green");
            System.out.println("4. Blue");
            System.out.print(">> ");

            int choice = 0;
            try{
                choice = getScanner().nextInt();
            }
            catch(InputMismatchException e){
                System.out.println("ERROR - Insert an int number");
                System.out.println();
            }
            getScanner().nextLine();

            switch (choice){
                case 1:
                    color = Color.RED;
                    break;
                case 2:
                    color = Color.YELLOW;
                    break;
                case 3:
                    color = Color.GREEN;
                    break;
                case 4:
                    color = Color.BLUE;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }

        JoinGameResponse joinGameResponse = (JoinGameResponse) getClient().sendRequest(new JoinGameRequest(username, color));
        if(joinGameResponse.isOk()){
            System.out.println("joined");
        }
        else{
            switch(joinGameResponse.getCause()){
                case JoinGameResponseCause.FULL:
                    System.out.println("lobby is full");
                    break;
                case JoinGameResponseCause.COLOR_TAKEN:
                    System.out.println("color already taken");
                    break;
                case JoinGameResponseCause.NO_LOBBY:
                    System.out.println("no lobby available");
                    break;
                case JoinGameResponseCause.USERNAME_AND_COLOR_TAKEN:
                    System.out.println("username and color already taken");
                    break;
                case JoinGameResponseCause.USERNAME_TAKEN:
                    System.out.println("username already taken");
                    break;
            }

            //drawInterface();
        }
    }

    private String selectColor(){
        String color = null;

        while(color == null){
            System.out.println("Select Color");
            System.out.println("1. Red");
            System.out.println("2. Yellow");
            System.out.println("3. Green");
            System.out.println("4. Blue");
            int choice = 0;
            try{
                choice = getScanner().nextInt();
            }
            catch(InputMismatchException e){
                System.out.println("ERROR - Insert an int number");
                System.out.println();
            }
            getScanner().nextLine();

            switch (choice){
                case 1:
                    color = "red";
                    break;
                case 2:
                    color = "yellow";
                    break;
                case 3:
                    color = "green";
                    break;
                case 4:
                    color = "blue";
                    break;
                default:
                    System.out.println("Invalid choice");
                    System.out.println();
            }
        }

        return color;
    }


    public void switchToNextScene(){
        WaitingController waitingController = new WaitingController(getClient());
        waitingController.drawInterface();
    }

    @Override
    public void onMessageReceived(Message message) {

    }
}
