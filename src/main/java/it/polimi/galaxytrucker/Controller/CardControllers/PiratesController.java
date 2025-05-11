package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.ConnectionController;
import it.polimi.galaxytrucker.Controller.Controller;
import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Model.Cards.Pirates;
import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.ChooseCannonsMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.RewardMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.UpdatePositionsMessage;
import it.polimi.galaxytrucker.Network.Server.Server;
import javafx.scene.effect.Effect;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * The PiratesController class extends the Controller class and implements the Runnable interface.
 * It is responsible for overseeing the game logic related to the 'Pirates' card,
 * particularly managing the selection phases, applying effects, rewards, and penalties to players,
 * and updating the game state based on the card's effect.
 */
public class PiratesController extends Controller implements Runnable{
    private Model model;
    private HashMap<Player, Boolean> selectionPhases;
    private int rewardAccepted;
    private Pirates card;

    public PiratesController(Server server, Pirates card) {
        super(server);
        model = Model.instance();
        this.card = card;
        selectionPhases = new HashMap<>();
        for(Player p : model.getCardboard().getOrderedPlayers()){
            selectionPhases.put(p, false);
        }
        rewardAccepted = 0;
    }

    @Override
    public void endSelection(Player player){
        selectionPhases.put(player, true);
    }

    @Override
    public void setRewardAccepted(int rewardAccepted){
        this.rewardAccepted = rewardAccepted;
    }

    public Pirates getCard() {
        return card;
    }

    @Override
    public void run() {
        Player winner = null;
        ArrayList<Player> losers = new ArrayList<>();

        for(Player p : model.getCardboard().getOrderedPlayers()){
            //invia message a p di scegliere cannoni
            try {
                Server.sendMessageToUser(p.getUsername(), new ChooseCannonsMessage());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            while(selectionPhases.get(p) == false){} //Aspetta che p abbia finito di scegliere

            //crea ctx
            EffectContext ctx = new EffectContext();
            ctx.setTarget(p);

            //applyEffect
            card.effect(ctx);

            //se ha perso aggiungi ai loser
            //se ha pareggiato continue;
            //se ha vinto allora break;
            if(ctx.getWinner() == 0){continue;}
            if(ctx.getWinner() == 1){
                winner = p;
                break;
            }
            if(ctx.getWinner() == -1){
                losers.add(p);
            }
        }
        //ApplyReward al vincitore (richiesta reward + modifche)
        if(winner != null){
            try{
                Server.sendMessageToUser(winner.getUsername(), new RewardMessage());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            while(rewardAccepted == 0){}

            if(rewardAccepted == 1){
                card.applyReward(model.getCardboard(), winner);
            }
        }
        //ApplyPenalty losers
        card.applyPenalty(losers);

        //Broadcast modifiche
        MidGameController midGameController = MidGameController.getInstance();
        try {
            midGameController.updatePositions();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        deactivateCannons();
    }

    private void deactivateCannons(){
        for(Player p : model.getCardboard().getOrderedPlayers()){
            p.getBoard().deactivateCannons();
        }
    }
}
