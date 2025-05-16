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
        String os = System.getProperty("os.name").toLowerCase();

        try {
            if (os.contains("windows")) {
                // Usa cls per Windows
                ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "cls");
                pb.inheritIO().start().waitFor();
            } else {
                // Usa clear per Unix/Linux/MacOS
                ProcessBuilder pb = new ProcessBuilder("clear");
                pb.inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }
}
