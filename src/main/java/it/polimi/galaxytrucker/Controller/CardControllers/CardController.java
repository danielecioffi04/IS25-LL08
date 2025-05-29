package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.Controller;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Network.Server.Server;

public abstract class CardController extends Controller implements Runnable{
    boolean effectEnded = false;
    boolean shootingPhaseStarted = false;

    public boolean isShootingPhaseStarted() {
        return shootingPhaseStarted;
    }

    public void setShootingPhaseStarted(boolean shootingPhaseStarted) {
        this.shootingPhaseStarted = shootingPhaseStarted;
    }

    public boolean isEffectEnded() {
        return effectEnded;
    }

    public void setEffectEnded(boolean effectEnded) {
        this.effectEnded = effectEnded;
    }

    public CardController(Server server) {
        super(server);
    }

    public void endSelection(Player player){}

    public void setRewardAccepted(int rewardAccepted){}

    public void setShieldChoice(Player p, int choice){}

    public void setCannonChoice(Player p, int choice){}

    public void setPlanetChoice(Player p, int choice){}
}
