package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;


/**
 * Abstract base class that acts as a general controller for handling server-related operations.
 * It provides common functionality for specific controller implementations that manage different game phases
 * or tasks.
 */
public abstract class Controller {
    private final Server server;

    public Controller(Server server){
        this.server = server;
    }

    public Server getServer() {
        return server;
    }

    public void broadcastMessageLater(Message message){
        Thread t = new Thread(()->{
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            try {
                getServer().broadcastMessage(message);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        t.start();
    }
}
