package it.polimi.galaxytrucker.CLI.MainMenu;

import it.polimi.galaxytrucker.Network.Client.Client;
import it.polimi.galaxytrucker.Network.Messages.MessageListener;

import java.util.Scanner;

public abstract class CLIController implements MessageListener {
    private final Client client;
    private Scanner scanner;

    protected CLIController(Client client) {
        this.client = client;
        scanner = new Scanner(System.in);
    }

    public Scanner getScanner() {
        return scanner;
    }

    public abstract void drawInterface();
}
