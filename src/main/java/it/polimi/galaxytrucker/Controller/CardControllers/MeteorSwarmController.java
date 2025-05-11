package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.Controller;
import it.polimi.galaxytrucker.Model.Cards.MeteorSwarm;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Network.Server.Server;

public class MeteorSwarmController extends Controller implements Runnable{
    private final Model model;
    private final MeteorSwarm card;

    public MeteorSwarmController(Server server, MeteorSwarm card) {
        super(server);
        this.model = Model.instance();
        this.card = card;
    }


    @Override
    public void run() {

    }
}
