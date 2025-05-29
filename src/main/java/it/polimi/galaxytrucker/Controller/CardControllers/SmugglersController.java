package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Model.Cards.Smugglers;
import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.ChooseCannonsMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.EffectEndedMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.EffectStartedMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.RewardMessage;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * The SmugglersController class is responsible for managing the "Smugglers" game phase,
 * where players interact with the Smugglers card. This class handles player actions,
 * enforces the game rules for this phase, and applies the appropriate rewards and penalties
 * based on the outcome of the interactions. The class also ensures synchronization with the
 * server and updates the game state as necessary.
 */
public class SmugglersController extends CardController {
    private Model model;
    private HashMap<Player, Boolean> selectionPhases;
    private int rewardAccepted;
    private Smugglers card;

    public SmugglersController(Server server, Smugglers card) {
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

    public Smugglers getCard() {
        return card;
    }

    @Override
    public void run() {
        try {
            Server.sendMessageToUser(model.getCardboard().getLeader().getUsername(), new EffectStartedMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Player winner = null;
        ArrayList<Player> losers = new ArrayList<>();

        for(Player p : model.getCardboard().getOrderedPlayers()){
            //invia message a p di scegliere cannoni
            try {
                Server.sendMessageToUser(p.getUsername(), new ChooseCannonsMessage());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            while(selectionPhases.get(p) == false){
                if(model.getCardboard().getLosers().contains(p)) break;
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            } //Aspetta che p abbia finito di scegliere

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

            while(rewardAccepted == 0){
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            if(rewardAccepted == 1){
                card.applyReward(model.getCardboard(), winner);
            }
        }
        //ApplyPenalty losers
        card.applyPenalty(losers);

        //Broadcast modifiche
        MidGameController midGameController = MidGameController.getInstance();
        try {
            model.getCardboard().checkAndSetLosers();
            midGameController.updatePositions();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        deactivateCannons();
        try {
            Server.sendMessageToUser(model.getCardboard().getLeader().getUsername(), new EffectEndedMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        setEffectEnded(true);
    }

    private void deactivateCannons(){
        for(Player p : model.getCardboard().getOrderedPlayers()){
            p.getBoard().deactivateCannons();
        }
    }

}
