package it.polimi.galaxytrucker.CLI.MainMenu;

import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.MessageListener;

import java.io.IOException;
import java.util.Scanner;

public abstract class CLIController implements MessageListener {
    private final Client client;
    private Scanner scanner;

    protected CLIController(Client client) {
        this.client = client;
        scanner = new Scanner(System.in);
        client.addMessageListener(this);
    }

    public Scanner getScanner() {
        return scanner;
    }

    public Client getClient() {
        return client;
    }

    public void switchScene(CLIController controller) throws InterruptedException, IOException {
        controller.drawInterface();
    }

    public abstract void drawInterface() throws InterruptedException, IOException;

    public void clearConsole() {
        try {
            // Usa Bash per tutti i sistemi
            ProcessBuilder pb = new ProcessBuilder("bash", "-c", "clear");
            pb.inheritIO().start().waitFor();
        } catch (Exception e) {
            // Fallback ANSI escape code
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }
}
