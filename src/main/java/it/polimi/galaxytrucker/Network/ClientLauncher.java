package it.polimi.galaxytrucker.Network;

import it.polimi.galaxytrucker.Network.Client.Client;

public class gClientLauncher {
    public static void main(String args[]){
        Client client =new Client(args[0], Integer.parseInt(args[1]));
        Thread t;
        //If the server refuses the connection then the thread must not be started
        if(client.getSocketWrapper() != null && !client.getSocketWrapper().getSocket().isClosed()){
            t = new Thread(client);
            t.start();
        }
    }
}
