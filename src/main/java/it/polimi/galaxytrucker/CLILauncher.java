package it.polimi.galaxytrucker;

import it.polimi.galaxytrucker.CLI.ASCII_ART.ASCIIStrings;
import it.polimi.galaxytrucker.CLI.ASCII_ART.AnsiColors;
import it.polimi.galaxytrucker.CLI.ASCII_ART.AsciiArtCentering;
import it.polimi.galaxytrucker.CLI.MainMenu.MainMenuController;
import it.polimi.galaxytrucker.Controller.MainController;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;
import java.util.Scanner;

public class CLILauncher {
    private static AsciiArtCentering asciiArtCentering = new AsciiArtCentering();
    private static ASCIIStrings asciiStrings = new ASCIIStrings();

    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        Client client = null;
        boolean connected = false;
        asciiArtCentering.drawAscii(asciiStrings.getLogin(), AnsiColors.GREEN);

        while(!connected){
            System.out.println("Insert server IP: ");
            String serverAddress = scanner.nextLine();
            System.out.println("Insert server port: ");
            int serverPort = scanner.nextInt();
            scanner.nextLine(); //consumes \n

            try {
                client = new Client(serverAddress, serverPort);
                connected = true;
                System.out.println("Succesfully connected!");
            } catch (Exception e) {
                System.err.println("An error occurred while trying to connect to the specified Server, check again and retry");
            }
        }

        MainMenuController mainMenuController = new MainMenuController(client);
        mainMenuController.drawInterface();
    }
}
