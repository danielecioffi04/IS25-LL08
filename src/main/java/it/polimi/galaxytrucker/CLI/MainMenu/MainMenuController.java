package it.polimi.galaxytrucker.CLI.MainMenu;

import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;

public class MainMenuController extends CLIController{

    public MainMenuController(Client client) {
        super(client);
    }

    @Override
    public void drawInterface() {
        System.out.println("Select an option");
        System.out.println("1. Create new game");
        System.out.println("2. Join game");
        System.out.println(">> ");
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

    public void joinGame(){
        System.out.println("joined");
    }

    @Override
    public void onMessageReceived(Message message) {

    }
}
