package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Model.Cards.MeteorSwarm;
import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;
import it.polimi.galaxytrucker.Model.Enums.ProtectionType;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Model.Tiles.Tile;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.*;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;
import java.util.HashMap;
import java.util.Random;

public class MeteorSwarmController extends CardController{
    private final Model model;
    private final MeteorSwarm card;
    private boolean asteroidPhaseEnded = false;
    private HashMap<Player, Integer> shieldChoices;
    private HashMap<Player, Integer> cannonChoices;
    private int nAsteroidShots;

    public MeteorSwarmController(Server server, MeteorSwarm card) {
        super(server);
        this.model = Model.instance();
        this.card = card;
        shieldChoices = new HashMap<>();
        cannonChoices = new HashMap<>();
        for(Player p : model.getPlayers()){
            shieldChoices.put(p, 0);
            cannonChoices.put(p, 0);
        }
    }

    public boolean isAsteroidPhaseEnded() {
        return asteroidPhaseEnded;
    }

    @Override
    public void setShieldChoice(Player p, int choice){
        shieldChoices.put(p, choice);
    }

    @Override
    public void setCannonChoice(Player p, int choice){
        cannonChoices.put(p, choice);
    }

    @Override
    public void run() {
        try {
            Server.sendMessageToUser(model.getCardboard().getLeader().getUsername(), new EffectStartedMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            Thread.sleep(100);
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

        try {
            Server.sendMessageToUser(model.getCardboard().getLeader().getUsername(), new EffectEndedMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        model.getCardboard().checkAndSetLosers();
        setEffectEnded(true);
    }

    public void shootAsteroids() throws IOException, InterruptedException {
        //Genera trajectory
        Random rand = new Random();
        int dice = rand.nextInt(11)+2;

        //comunica trajectory
        Meteor meteor = card.getMeteors().get(nAsteroidShots);
        for(Player p : model.getCardboard().getOrderedPlayers()) Server.sendMessageToUser(p.getUsername(), new DiceResultMessage(dice, meteor.getDirection(), meteor.isBig()));

        //controlla dove colpisce
        for(Player p : model.getCardboard().getOrderedPlayers()){
            Tile target = p.getBoard().findFirstHitTile(dice, meteor.getDirection());
            if(target == null) continue;

            ProtectionType protectionType = p.getBoard().isTileProtected(dice, meteor, target);
            if(protectionType == ProtectionType.NOT_PROTECTED || !p.getBoard().hasBatteries()) p.getBoard().meteorHit(dice, meteor, false);
            else if(protectionType == ProtectionType.SHIELD){
                Server.sendMessageToUser(p.getUsername(), new UseShieldMessage());
                while(shieldChoices.get(p) == 0){
                    Thread.sleep(300);
                    if(model.getCardboard().getLosers().contains(p)) break;
                }
                if(shieldChoices.get(p) == 1) p.getBoard().meteorHit(dice, meteor, true);
                else p.getBoard().meteorHit(dice, meteor, false);
            }
            else if(protectionType == ProtectionType.DOUBLE_CANNON){
                Server.sendMessageToUser(p.getUsername(), new UseDoubleCannonMessage());
                while(cannonChoices.get(p) == 0){
                    Thread.sleep(300);
                    if(model.getCardboard().getLosers().contains(p)) break;
                }
                if(cannonChoices.get(p) == 1) p.getBoard().meteorHit(dice, meteor, true);
                else p.getBoard().meteorHit(dice, meteor, false);
            }
            else{
                p.getBoard().meteorHit(dice, meteor, true);
            }
            shieldChoices.put(p, 0);
            cannonChoices.put(p, 0);
            Server.sendMessageToUser(p.getUsername(), new ShipChangedMessage());
        }
        nAsteroidShots++;

        if(nAsteroidShots == card.getMeteors().size()) asteroidPhaseEnded = true;
    }
}
