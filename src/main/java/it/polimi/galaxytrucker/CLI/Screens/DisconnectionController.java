package it.polimi.galaxytrucker.CLI.Screens;

import it.polimi.galaxytrucker.CLI.ASCII_ART.ASCIIStrings;
import it.polimi.galaxytrucker.CLI.ASCII_ART.AnsiColors;
import it.polimi.galaxytrucker.CLI.ASCII_ART.AsciiArtCentering;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.Message;

import java.io.IOException;

public class DisconnectionController extends CLIController{
    private final AsciiArtCentering asciiArtCentering = new AsciiArtCentering();
    private final ASCIIStrings asciiStrings = new ASCIIStrings();

    protected DisconnectionController(Client client) {
        super(client);
    }

    @Override
    public void drawInterface() {
        clearConsole();
        asciiArtCentering.drawAscii(asciiStrings.getError(), AnsiColors.RED);
        System.out.println("ERROR - DISCONNECTED :(");
    }

    @Override
    public void onMessageReceived(Message message) {

    }
}
