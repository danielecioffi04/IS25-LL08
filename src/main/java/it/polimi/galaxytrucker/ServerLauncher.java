package it.polimi.galaxytrucker;

import it.polimi.galaxytrucker.Controller.MainController;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ServerLauncher {
    public static void main(String[] args) throws IOException, ClassNotFoundException, InterruptedException {
        Scanner scan = new Scanner(System.in);
        boolean ok = false;
        Server server = null;
        int port = 0;

        while(!ok){
            try {
                System.out.println("On what port do you want the server to run?");
                System.out.print(">> ");
                port = scan.nextInt();
                scan.nextLine();
                server = new Server(port);
                ok = true;
            } catch (IOException | NumberFormatException e) {
                System.out.println("Unable to run server, please specify another port");
            } catch (InputMismatchException e){
                scan.nextLine();
                System.out.println("Invalid port, try again");
            } catch (IllegalArgumentException e){
                scan.nextLine();
                System.out.println("Invalid port, try again");
            }
        }

        System.out.println("Server running on port "+ port);
        MainController mainController = new MainController(server);
        mainController.start();
    }
}