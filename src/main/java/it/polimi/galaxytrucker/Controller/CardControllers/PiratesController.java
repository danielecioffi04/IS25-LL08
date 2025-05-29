package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Model.Cards.Pirates;
import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;
import it.polimi.galaxytrucker.Model.Enums.ProtectionType;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Model.Tiles.Tile;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.*;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

/**
 * The PiratesController class extends the Controller class and implements the Runnable interface.
 * It is responsible for overseeing the game logic related to the 'Pirates' card,
 * particularly managing the selection phases, applying effects, rewards, and penalties to players,
 * and updating the game state based on the card's effect.
 */
public class PiratesController extends CardController{
    private Model model;
    private HashMap<Player, Boolean> selectionPhases;
    private HashMap<Player, Integer> shieldChoices;
    private int rewardAccepted;
    private Pirates card;
    private ArrayList<Player> losers;
    private int nAsteroidShots = 0;
    private boolean asteroidPhaseEnded = false;

    public PiratesController(Server server, Pirates card) {
        super(server);
        model = Model.instance();
        this.card = card;
        losers = new ArrayList<>();
        shieldChoices = new HashMap<>();
        selectionPhases = new HashMap<>();
        for(Player p : model.getCardboard().getOrderedPlayers()){
            selectionPhases.put(p, false);
            shieldChoices.put(p, 0);
        }
        rewardAccepted = 0;
    }

    public boolean isAsteroidPhaseEnded() {
        return asteroidPhaseEnded;
    }

    @Override
    public void endSelection(Player player){
        selectionPhases.put(player, true);
    }

    @Override
    public void setRewardAccepted(int rewardAccepted){
        this.rewardAccepted = rewardAccepted;
    }

    @Override
    public void setShieldChoice(Player p, int choice){
        shieldChoices.put(p, choice);
    }


    public Pirates getCard() {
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

        model.getCardboard().checkAndSetLosers();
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
                if(model.getCardboard().getLosers().contains(winner)) break;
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
        if(!losers.isEmpty()){
            try {
                Thread.sleep(500);
                setShootingPhaseStarted(true);
                Server.sendMessageToUser(model.getCardboard().getLeader().getUsername(), new MeteorShootingPhaseStartedMessage());
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            while(!asteroidPhaseEnded){
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            try {
                setShootingPhaseStarted(false);
                getServer().broadcastMessage(new MeteorShootingPhaseEndedMessage());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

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
            Thread.sleep(500);
            Server.sendMessageToUser(model.getCardboard().getLeader().getUsername(), new EffectEndedMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        setEffectEnded(true);
    }

    public void shootAsteroids() throws IOException {
        //Genera trajectory
        Random rand = new Random();
        int dice = rand.nextInt(11)+2;

        //comunica trajectory

        Meteor meteor = card.getMeteors().get(nAsteroidShots);
        for(Player p : losers) Server.sendMessageToUser(p.getUsername(), new DiceResultMessage(dice, meteor.getDirection(), meteor.isBig()));

        //controlla dove colpisce
        for(Player p : losers){
            Tile target = p.getBoard().findFirstHitTile(dice, meteor.getDirection());
            if(target == null) continue;

            ProtectionType protectionType = p.getBoard().isTileProtected(dice, meteor, target);
            if(protectionType != ProtectionType.SHIELD) p.getBoard().meteorHit(dice, meteor, false);
            else{
                Server.sendMessageToUser(p.getUsername(), new UseShieldMessage());
                while(shieldChoices.get(p) == 0){}
                if(shieldChoices.get(p) == 1) p.getBoard().meteorHit(dice, meteor, true);
                else p.getBoard().meteorHit(dice, meteor, false);
            }
            shieldChoices.put(p, 0);

            Server.sendMessageToUser(p.getUsername(), new ShipChangedMessage());
        }
        nAsteroidShots++;

        if(nAsteroidShots == card.getMeteors().size()) asteroidPhaseEnded = true;
    }

    private void deactivateCannons(){
        for(Player p : model.getCardboard().getOrderedPlayers()){
            p.getBoard().deactivateCannons();
        }
    }
}
