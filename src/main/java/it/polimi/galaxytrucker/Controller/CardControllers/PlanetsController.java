package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Model.Cards.Planets;
import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.ChoosePlanetMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.EffectEndedMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.EffectStartedMessage;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;
import java.util.HashMap;

public class PlanetsController extends CardController{
    private Model model;
    private Planets card;
    private HashMap<Player, Integer> planetsChoices;

    public PlanetsController(Server server, Planets card) {
        super(server);
        model = Model.instance();
        this.card = card;
        planetsChoices = new HashMap<>();
        for(Player p : model.getCardboard().getOrderedPlayers()){
            planetsChoices.put(p, -1);
        }
    }

    @Override
    public void setPlanetChoice(Player p, int choice){
        planetsChoices.put(p, choice);
    }

    @Override
    public void run() {
        try {
            Server.sendMessageToUser(model.getCardboard().getLeader().getUsername(), new EffectStartedMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        for(Player p : model.getCardboard().getOrderedPlayers()){
            //invia message a p di scegliere cannoni
            try {
                Server.sendMessageToUser(p.getUsername(), new ChoosePlanetMessage(card.getAvailablePlanets()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            while(planetsChoices.get(p) == -1){
                if(model.getCardboard().getLosers().contains(p)) break;
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            if(planetsChoices.get(p) == -2){
                continue;
            }

            EffectContext ctx = new EffectContext();
            ctx.setCardboard(model.getCardboard());
            ctx.setTarget(p);
            ctx.setPlanet(planetsChoices.get(p));

            card.effect(ctx);
        }

        //Broadcast modifiche
        MidGameController midGameController = MidGameController.getInstance();
        try {
            model.getCardboard().checkAndSetLosers();
            midGameController.updatePositions();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            Server.sendMessageToUser(model.getCardboard().getLeader().getUsername(), new EffectEndedMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        setEffectEnded(true);
    }
}
