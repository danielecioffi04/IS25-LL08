package it.polimi.galaxytrucker.CLI.Screens;

import it.polimi.galaxytrucker.CLI.ASCII_ART.ASCIIStrings;
import it.polimi.galaxytrucker.CLI.ASCII_ART.AnsiColors;
import it.polimi.galaxytrucker.CLI.ASCII_ART.AsciiArtCentering;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.LobbyReadyMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.GetUsernameAndColorRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.GetUsernameAndColorResponse;

import java.io.IOException;

public class WaitingController extends CLIController{
    private boolean lobbyReady = false;

    protected WaitingController(Client client) {
        super(client);
    }

    @Override
    public void drawInterface() throws IOException{
        clearConsole();
        asciiArtCentering.drawAscii(asciiStrings.getWaiting(), AnsiColors.GREEN);
        GetUsernameAndColorResponse response = (GetUsernameAndColorResponse) getClient().sendRequest(new GetUsernameAndColorRequest());
        System.out.println("Username: " + response.getUsername());
        System.out.println("Color: " + response.getColor());
        System.out.println("Waiting for players...");

        while(true) {
            if(isDisconnected || lobbyReady) {
                break;
            }
        } //aspettando che entrino players

        if(isDisconnected) switchToDisconnectionScene();
        if(lobbyReady) {switchToShipBuildingScene();}
    }

    @Override
    public void onMessageReceived(Message message) {
        if(message instanceof LobbyReadyMessage){
            this.lobbyReady = true; // Imposta il flag
            System.out.println("\nLOBBY READY!");

            /*
            if (getScanner() != null) {
                getScanner().close();
            }
             */
        }
        if(message instanceof DisconnectedMessage){
            this.isDisconnected = true; // Imposta il flag
            System.err.println("\nSERVER DISCONNECTED! - press \"enter\" to view the error page");

            if (getScanner() != null) {
                getScanner().close();
            }
        }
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

    public void switchToShipBuildingScene() throws IOException{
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
}
