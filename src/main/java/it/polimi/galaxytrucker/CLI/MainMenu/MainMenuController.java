package it.polimi.galaxytrucker.CLI.MainMenu;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.LobbyReadyMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.JoinGameRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.JoinGameResponse;

import java.io.IOException;

public class MainMenuController extends CLIController{

    public MainMenuController(Client client) {
        super(client);
    }

    @Override
    public void drawInterface() {
        //Pulisci terminale
        System.out.println("Select an option");
        System.out.println("1. Create new game");
        System.out.println("2. Join game");
        System.out.print(">> ");
        int choice = getScanner().nextInt();

        switch (choice){
            case 1:
                break;

            case 2:
                break;

            default:
                System.out.println("Invalid choice");
        }
    }

    public void createNewGame(){
        System.out.println("created");
    }

    public void joinGame() throws IOException {
        System.out.println("joined");
        JoinGameResponse joinGameResponse = (JoinGameResponse) getClient().sendRequest(new JoinGameRequest("K", Color.RED));

    }

    public void switchToNextScene(){
        WaitingController waitingController = new WaitingController(getClient());
        waitingController.drawInterface();
    }

    @Override
    public void onMessageReceived(Message message) {

    }
}
