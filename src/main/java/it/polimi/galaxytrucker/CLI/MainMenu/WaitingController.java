package it.polimi.galaxytrucker.CLI.MainMenu;

import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.LobbyReadyMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;

public class WaitingController extends CLIController{

    protected WaitingController(Client client) {
        super(client);
    }

    @Override
    public void drawInterface() {
        System.out.println("Nuovo controller");
    }

    @Override
    public void onMessageReceived(Message message) {
        if(message instanceof LobbyReadyMessage){
            //
        }
    }
}
