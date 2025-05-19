package it.polimi.galaxytrucker.CLI.Screens;

import it.polimi.galaxytrucker.CLI.ASCII_ART.ASCIIStrings;
import it.polimi.galaxytrucker.CLI.ASCII_ART.AsciiArtCentering;
import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.MessageListener;

import java.io.IOException;
import java.util.Scanner;

public abstract class CLIController implements MessageListener {
    private final Client client;
    protected volatile boolean isDisconnected = false;
    protected volatile AsciiArtCentering asciiArtCentering;
    protected volatile ASCIIStrings asciiStrings;
    private Scanner scanner;

    protected CLIController(Client client) {
        this.client = client;
        scanner = new Scanner(System.in);
        client.addMessageListener(this);
        asciiArtCentering = new AsciiArtCentering();
        asciiStrings = new ASCIIStrings();
    }

    public Scanner getScanner() {
        return scanner;
    }

    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

    public Client getClient() {
        return client;
    }

    public abstract void drawInterface() throws InterruptedException, IOException;

    public static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");

            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                try {
                    new ProcessBuilder("bash", "-c", "clear").inheritIO().start().waitFor();
                } catch (IOException e) {
                    System.out.print("\033[H\033[2J");
                    System.out.flush();
                }
            }
        } catch (final Exception e) {
            System.err.println("Errore durante il tentativo di pulire la console: " + e.getMessage());
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }
}
