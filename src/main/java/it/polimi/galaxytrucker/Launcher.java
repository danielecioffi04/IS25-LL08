package it.polimi.galaxytrucker;

import java.io.IOException;
import java.util.Scanner;

public class Launcher {
    public static void main(String[] args) throws IOException, ClassNotFoundException, InterruptedException {
        Scanner scan = new Scanner(System.in);
        System.out.println("What do you want to run?");
        System.out.println("[1] - Server");
        System.out.println("[2] - Client");
        System.out.print(">> ");
        int choice = scan.nextInt();
        scan.nextLine();

        if(choice == 1) ServerLauncher.main(args);
        else ClientLauncher.main(args);
    }
}
