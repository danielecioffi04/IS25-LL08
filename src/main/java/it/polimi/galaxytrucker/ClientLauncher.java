package it.polimi.galaxytrucker;

import java.io.IOException;
import java.util.Scanner;

public class ClientLauncher {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner scan = new Scanner(System.in);
        System.out.println("What type of client?");
        System.out.println("[1] - TUI");
        System.out.println("[2] - GUI");
        System.out.print(">> ");
        int choice = scan.nextInt();
        scan.nextLine();

        if(choice == 1) CLILauncher.main(args);
        else GUILauncher.main(args);
    }
}
