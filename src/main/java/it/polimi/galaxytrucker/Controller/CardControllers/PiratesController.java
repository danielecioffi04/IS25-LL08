package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.ConnectionController;
import it.polimi.galaxytrucker.Controller.Controller;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.ChooseCannonsMessage;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;
import java.util.HashMap;

public class PiratesController extends Controller implements Runnable{
    private Model model;
    private HashMap<Player, Boolean> selectionPhases;

    public PiratesController(Server server) {
        super(server);
        model = Model.instance();
        selectionPhases = new HashMap<>();
        for(Player p : model.getCardboard().getOrderedPlayers()){
            selectionPhases.put(p, false);
        }
    }

    public void endSelection(){}


    @Override
    public void run() {
        for(Player p : model.getCardboard().getOrderedPlayers()){
            //invia message a p di scegliere cannoni
            try {
                Server.sendMessageToUser(p.getUsername(), new ChooseCannonsMessage());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            while(selectionPhases.get(p) == false){} //Aspetta che p abbia finito di scegliere
            //crea ctx
            //applyEffect
            //se ha perso aggiungi ai loser
            //se ha pareggiato continue;
            //se ha vinto allora break;
        }
        //ApplyReward al vincitore (richiesta reward + modifche)
        //ApplyPenalty ai losers
        //Broadcast modifiche
    }
}
