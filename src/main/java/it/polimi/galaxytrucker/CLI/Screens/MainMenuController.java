package it.polimi.galaxytrucker.CLI.Screens;

import it.polimi.galaxytrucker.GUI.menu.LobbyInfo;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.JoinGameRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.JoinGameResponse;
import it.polimi.galaxytrucker.Network.Responses.Utils.JoinGameResponseCause;
import it.polimi.galaxytrucker.CLI.ASCII_ART.*;
import javafx.application.Platform;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;

public class MainMenuController extends CLIController{

    public MainMenuController(Client client) {
        super(client);
    }

    @Override
    public void drawInterface() throws InterruptedException, IOException {
        //Pulisci terminale
        clearConsole();
        asciiArtCentering.drawAscii(asciiStrings.getMenu(), AnsiColors.GREEN);
        String ok = "";
        while(!ok.equals("ok") && !isDisconnected) {
            System.out.println("Select an option");
            System.out.println("1. Create new game");
            System.out.println("2. Join game");
            System.out.print(">> ");

            int choice = 0;
            try {
                choice = getScanner().nextInt();
            } catch (InputMismatchException e) {
                System.out.println("ERROR - Insert an integer number. Please try again.");
                getScanner().nextLine();
                continue;
            } catch (NoSuchElementException | IllegalStateException e) {
                System.err.println("Input stream closed due to server disconnection. Exiting main menu.");
                isDisconnected = true;
                break;
            }

            getScanner().nextLine();

            if (isDisconnected) {
                break;
            }

            switch (choice) {
                case 1:
                    ok = createNewGame();
                    if(isDisconnected){
                        ok = "";
                        break;
                    }
                    if(!ok.equals("ok")){
                        clearConsole();
                        asciiArtCentering.drawAscii(asciiStrings.getMenu(), AnsiColors.RED);
                        System.out.println(ok);
                        System.out.println();
                    }
                    break;

                case 2:
                    ok = joinGame();
                    if(isDisconnected){
                        ok = "";
                        break;
                    }
                    if(!ok.equals("ok")){
                        clearConsole();
                        asciiArtCentering.drawAscii(asciiStrings.getMenu(), AnsiColors.RED);
                        System.out.println(ok);
                        System.out.println();
                    }
                    break;

                default:
                    System.out.println("Invalid choice");
                    System.out.println();
            }
        }


        if (isDisconnected) {
            switchToDisconnectionScene();
        }
        else{
            switchToWaitingScene();
        }
    }

    public String createNewGame() throws InterruptedException, IOException {
        if (isDisconnected) return "DISCONNECTED"; // Aggiungi un controllo iniziale

        clearConsole();
        asciiArtCentering.drawAscii(asciiStrings.getCreatingGame(), AnsiColors.GREEN);
        System.out.println("Creating new game...");
        System.out.println();

        int players = selectNumberOfPlayers();
        if (isDisconnected) return "DISCONNECTED"; // Controllo dopo l'input

        clearConsole();
        asciiArtCentering.drawAscii(asciiStrings.getCreatingGame(), AnsiColors.GREEN);

        String flightType = selectFlightType();
        if (isDisconnected) return "DISCONNECTED";

        clearConsole();
        asciiArtCentering.drawAscii(asciiStrings.getCreatingGame(), AnsiColors.GREEN);

        System.out.println("Insert username");
        System.out.print(">> ");
        String username = "";
        try {
            username = getScanner().nextLine();
        } catch (NoSuchElementException | IllegalStateException e) {
            isDisconnected = true;
            return "DISCONNECTED";
        }
        if (isDisconnected) return "DISCONNECTED";


        clearConsole();
        asciiArtCentering.drawAscii(asciiStrings.getCreatingGame(), AnsiColors.GREEN);

        String color = selectColor();
        if (isDisconnected) return "DISCONNECTED";

        clearConsole();
        asciiArtCentering.drawAscii(asciiStrings.getCreatingGame(), AnsiColors.GREEN);

        LobbyInfo lobbyInfo = new LobbyInfo(players, flightType, username, color);

        CreateGameResponse createGameResponse = (CreateGameResponse) getClient().sendRequest(new CreateGameRequest(lobbyInfo));
        if(!createGameResponse.isOk()) {
            return "ERROR - A game already exists, try to select \"Join game\"";
        }
        else{
            //switchToWaitingScene(); // Questo potrebbe bloccare o inviare messaggi, potrebbe necessitare di un controllo `isDisconnected`
            return "ok";
        }
    }

    private int selectNumberOfPlayers() {
        int players = 0;
        while(players < 2 || players > 4){
            // Se disconnessi, esci immediatamente
            if (isDisconnected) return -1; // O lancia un'eccezione, a seconda della gestione

            System.out.println("Number of players? (2-4)");
            System.out.print(">> ");
            try{
                players = getScanner().nextInt();
            }
            catch(InputMismatchException e){
                System.out.println("ERROR - Insert an int number");
                System.out.println();
                getScanner().nextLine();
                continue;
            } catch (NoSuchElementException | IllegalStateException e) {
                isDisconnected = true; // Segnala disconnessione
                return -1; // O gestisci come un errore fatale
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
            if (isDisconnected) return "DISCONNECTED";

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
            catch (NoSuchElementException | IllegalStateException e) {
                isDisconnected = true;
                return "DISCONNECTED";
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

    public String joinGame() throws InterruptedException, IOException {
        if (isDisconnected) return "DISCONNECTED"; // Controllo iniziale

        clearConsole();
        asciiArtCentering.drawAscii(asciiStrings.getJoiningGame(), AnsiColors.GREEN);
        System.out.println("Joining game...");
        System.out.println("Insert username");
        System.out.print(">> ");
        String username = "";
        try {
            username = getScanner().nextLine();
        } catch (NoSuchElementException | IllegalStateException e) {
            isDisconnected = true;
            return "DISCONNECTED";
        }
        if (isDisconnected) return "DISCONNECTED";

        clearConsole();
        asciiArtCentering.drawAscii(asciiStrings.getJoiningGame(), AnsiColors.GREEN);

        Color color = null;
        while(color == null){
            if (isDisconnected) return "DISCONNECTED";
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
            } catch (NoSuchElementException | IllegalStateException e) {
                isDisconnected = true;
                return "DISCONNECTED";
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
                    System.out.println();
                    System.out.println("Invalid choice");
                    System.out.println();
            }
        }

        JoinGameResponse joinGameResponse = (JoinGameResponse) getClient().sendRequest(new JoinGameRequest(username, color));
        if(joinGameResponse.isOk() && !joinGameResponse.isCanSkipLoading()){
            switchToWaitingScene();
            return "ok";
        }
        else if(joinGameResponse.isOk() && joinGameResponse.isCanSkipLoading()){
            switchToShipBuildingScene();
            return "ok";
        }
        else if(!joinGameResponse.isOk()){
            switch(joinGameResponse.getCause()){
                case JoinGameResponseCause.FULL:
                    return "ERROR - lobby is full";
                case JoinGameResponseCause.COLOR_TAKEN:
                    return "ERROR - color already taken";
                case JoinGameResponseCause.NO_LOBBY:
                    return "ERROR - no lobby available, try to create a new game";
                case JoinGameResponseCause.USERNAME_AND_COLOR_TAKEN:
                    return "ERROR - username and color already taken";
                case JoinGameResponseCause.USERNAME_TAKEN:
                    return "ERROR - username already taken";
            }
        }

        return "ok";
    }

    private String selectColor(){
        String color = null;

        while(color == null){
            if (isDisconnected) return "DISCONNECTED";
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
            catch (NoSuchElementException | IllegalStateException e) {
                isDisconnected = true;
                return "DISCONNECTED";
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


    public void switchToWaitingScene() throws IOException {
        getClient().removeMessageListener(this);
        /*
        if (getScanner() != null) {
            getScanner().close();
            setScanner(null); // Rimuovi il riferimento
        }
        */

        WaitingController waitingController = new WaitingController(getClient());
        waitingController.drawInterface();
    }

    public void switchToShipBuildingScene() throws IOException, InterruptedException {
        getClient().removeMessageListener(this);
        /*
        if (getScanner() != null) {
            getScanner().close();
            setScanner(null); // Rimuovi il riferimento
        }
        */

        CLIShipBuildingController shipBuildingController = new CLIShipBuildingController(getClient());
        shipBuildingController.drawInterface();
    }

    public void switchToDisconnectionScene(){
        getClient().removeMessageListener(this);
        if (getScanner() != null) {
            getScanner().close();
            setScanner(null); // Rimuovi il riferimento
        }
        DisconnectionController disconnectionController = new DisconnectionController(getClient());
        disconnectionController.drawInterface();
    }

    @Override
    public void onMessageReceived(Message message) {
        if(message instanceof DisconnectedMessage){
            this.isDisconnected = true; // Imposta il flag
            System.err.println("\nSERVER DISCONNECTED! - press \"enter\" to view the error page");

            if (getScanner() != null) {
                getScanner().close();
            }
        }
    }
}
