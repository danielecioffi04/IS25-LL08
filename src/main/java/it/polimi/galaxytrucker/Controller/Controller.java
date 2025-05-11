package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Network.Server.Server;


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

    public void endSelection(Player player){}

    public void setRewardAccepted(int rewardAccepted){}

    public void setShieldChoice(Player p, int choice){}
}
