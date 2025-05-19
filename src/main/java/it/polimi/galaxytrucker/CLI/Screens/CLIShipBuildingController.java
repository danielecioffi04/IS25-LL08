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

            int choice = 0;
            try {
                choice = getScanner().nextInt();
            } catch (InputMismatchException e) {
                System.out.println();
                System.out.println("ERROR - Insert an integer number. Please try again.");
                System.out.println();
                getScanner().nextLine();
                continue;
            }catch (NoSuchElementException | IllegalStateException e) {
                System.err.println("Input stream closed due to server disconnection. Exiting main menu.");
                isDisconnected = true;
                break;
            }

            getScanner().nextLine();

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

        if(isDisconnected) {
            switchToDisconnectionScene();
        }
        else if(shipPhaseEnded) {
            //switchToErrorFixingScene();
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
            System.err.println("\nSERVER DISCONNECTED! - press \"enter\" to view the error page");

            if (getScanner() != null) {
                getScanner().close();
            }
        }
        if(message instanceof HourglassUpdatedMessage){

        }
        if(message instanceof ErrorPhaseStartedMessage){
            this.shipPhaseEnded = true;
            System.out.println("\nSHIP BUILDING PHASE ENDED - press \"enter\" to view the errors fixing page");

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

}
