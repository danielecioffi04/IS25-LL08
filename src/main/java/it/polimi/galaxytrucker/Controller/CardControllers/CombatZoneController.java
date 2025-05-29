package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Model.Cards.CombatZone;
import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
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

public class CombatZoneController extends CardController{
    private Model model;
    private HashMap<Player, Boolean> selectionPhases;
    private HashMap<Player, Integer> shieldChoices;
    private CombatZone card;
    private int nAsteroidShots = 0;
    private boolean asteroidPhaseEnded = false;
    private EffectContext ctx;

    public CombatZoneController(Server server, CombatZone card) {
        super(server);
        model = Model.instance();
        this.card = card;
        selectionPhases = new HashMap<>();
        shieldChoices = new HashMap<>();
        ctx = new EffectContext();
        for(Player p : model.getCardboard().getOrderedPlayers()){
            selectionPhases.put(p, false);
            shieldChoices.put(p, 0);
        }
    }

    public boolean isAsteroidPhaseEnded() {
        return asteroidPhaseEnded;
    }

    @Override
    public void endSelection(Player player){
        selectionPhases.put(player, true);
    }

    @Override
    public void setShieldChoice(Player p, int choice){
        shieldChoices.put(p, choice);
    }

    @Override
    public void run() {
        try {
            Server.sendMessageToUser(model.getCardboard().getLeader().getUsername(), new EffectStartedMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        ctx.setCardboard(model.getCardboard());

        for(Player p : model.getCardboard().getOrderedPlayers()) {
            //invia message a p di scegliere cannoni
            try {
                Server.sendMessageToUser(p.getUsername(), new ChooseCannonsAndEnginesMessage());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            while (!selectionPhases.get(p)) {
                try {
                    if(model.getCardboard().getLosers().contains(p)) break;
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        card.effect(ctx);

        if(ctx.getTarget() != null){
            try {
                Thread.sleep(500);
                setShootingPhaseStarted(true);
                Server.sendMessageToUser(ctx.getTarget().getUsername(), new MeteorShootingPhaseStartedMessage());
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            while(!asteroidPhaseEnded){
                if(model.getCardboard().getLosers().contains(ctx.getTarget())){
                    setShootingPhaseStarted(false);
                    break;
                }
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            try {
                setShootingPhaseStarted(false);
                Server.sendMessageToUser(ctx.getTarget().getUsername(), new MeteorShootingPhaseEndedMessage());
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
        deactivateEngines();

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

    private void deactivateCannons(){
        for(Player p : model.getCardboard().getOrderedPlayers()){
            p.getBoard().deactivateCannons();
        }
    }

    private void deactivateEngines(){
        for(Player p : model.getCardboard().getOrderedPlayers()){
            p.getBoard().deactivateEngines();
        }
    }

    public void shootAsteroids() throws IOException {
        //Genera trajectory
        Random rand = new Random();
        int dice = rand.nextInt(11)+2;

        //comunica trajectory


        Meteor meteor = card.getMeteors().get(nAsteroidShots);
        Server.sendMessageToUser(ctx.getTarget().getUsername(), new DiceResultMessage(dice, meteor.getDirection(), meteor.isBig()));

        //controlla dove colpisce

        Tile target = ctx.getTarget().getBoard().findFirstHitTile(dice, meteor.getDirection());

        if(target != null){
            ProtectionType protectionType = ctx.getTarget().getBoard().isTileProtected(dice, meteor, target);
            if(protectionType == ProtectionType.NOT_PROTECTED || !ctx.getTarget().getBoard().hasBatteries()) ctx.getTarget().getBoard().meteorHit(dice, meteor, false);
            else{
                Server.sendMessageToUser(ctx.getTarget().getUsername(), new UseShieldMessage());
                while(shieldChoices.get(ctx.getTarget()) == 0){
                    if(model.getCardboard().getLosers().contains(ctx.getTarget())) break;
                }
                if(shieldChoices.get(ctx.getTarget()) == 1) ctx.getTarget().getBoard().meteorHit(dice, meteor, true);
                else ctx.getTarget().getBoard().meteorHit(dice, meteor, false);
            }
            shieldChoices.put(ctx.getTarget(), 0);
        }

        nAsteroidShots++;

        if(nAsteroidShots == card.getMeteors().size()) asteroidPhaseEnded = true;
    }
}
