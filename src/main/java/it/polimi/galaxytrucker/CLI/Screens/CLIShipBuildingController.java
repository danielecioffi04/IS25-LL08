package it.polimi.galaxytrucker.CLI.Screens;

import it.polimi.galaxytrucker.CLI.ASCII_ART.AnsiColors;
import it.polimi.galaxytrucker.CLI.ASCII_ART.AsciiArtCentering;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.ConnectionMessages.DisconnectedMessage;
import it.polimi.galaxytrucker.Network.Messages.FixErrorsMessages.ErrorPhaseStartedMessage;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages.HourglassEndedMessage;
import it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages.HourglassUpdatedMessage;
import it.polimi.galaxytrucker.Network.Requests.ConnectionRequests.CreateGameRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.DrawTileRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.GetTileFromImageRequest;
import it.polimi.galaxytrucker.Network.Responses.ConnectionResponses.CreateGameResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.DrawTileResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.GetTileFromImageResponse;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;

public class CLIShipBuildingController extends CLIController{
    private boolean shipEnded = false;
    private boolean shipPhaseEnded = false;

    protected CLIShipBuildingController(Client client) {
        super(client);
    }

    @Override
    public void drawInterface() throws IOException {
        clearConsole();
        asciiArtCentering.drawAscii(asciiStrings.getShipBuilding(), AnsiColors.GREEN);

        while(!shipEnded && !isDisconnected && !shipPhaseEnded) {
            System.out.println("Select an option");
            System.out.println("1. Draw a tile");
            System.out.println("2. View discarded tiles");
            System.out.println("3. Flip hourglass");
            System.out.println("4. End assembly");
            System.out.print(">> ");

            String input;
            try {
                input = getScanner().nextLine();
            } catch (NoSuchElementException | IllegalStateException e) {
                isDisconnected = true;
                break;
            }

            if (isDisconnected || shipPhaseEnded) break;

            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("\nERROR - Insert an integer number. Please try again.\n");
                continue;
            }

            if (isDisconnected || shipPhaseEnded) {
                break;
            }

            switch(choice){
                case 1:
                    if(isDisconnected || shipPhaseEnded){
                        break;
                    }
                    drawTile();
                    break;
            }
        }

        if (isDisconnected) {
            System.out.println("\nSERVER DISCONNECTED - press Enter to continue...");
            try {
                getScanner().nextLine(); // Solo una pressione di invio
            } catch (NoSuchElementException | IllegalStateException e) {
                // ignore
            }
            switchToDisconnectionScene();
        } else if (shipPhaseEnded) {
            System.out.println("\nSHIP BUILDING PHASE ENDED - press Enter to continue...");
            try {
                getScanner().nextLine();
            } catch (NoSuchElementException | IllegalStateException e) {}
            // switchToErrorFixingScene();
        }
    }

    public void drawTile() throws IOException {
        if(isDisconnected || shipPhaseEnded) {return;}
        DrawTileResponse drawTileResponse = (DrawTileResponse) getClient().sendRequest(new DrawTileRequest());
        GetTileFromImageResponse getTileFromImageResponse = (GetTileFromImageResponse) getClient().sendRequest(new GetTileFromImageRequest(drawTileResponse.getTileImage()));

        clearConsole();
        asciiArtCentering.drawAscii(asciiStrings.getShipBuilding(), AnsiColors.GREEN);

        System.out.println();
        System.out.println(getTileFromImageResponse.getTile());
        System.out.println();
    }

    @Override
    public void onMessageReceived(Message message) {
        if(message instanceof DisconnectedMessage){
            this.isDisconnected = true; // Imposta il flag
        }
        if(message instanceof HourglassUpdatedMessage){

        }
        if(message instanceof ErrorPhaseStartedMessage){
            this.shipPhaseEnded = true;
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

}
