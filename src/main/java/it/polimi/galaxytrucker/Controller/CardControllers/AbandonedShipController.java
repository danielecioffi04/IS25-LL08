package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Model.Cards.AbandonedShip;
import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.EffectEndedMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.EffectStartedMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.RewardMessage;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;

public class AbandonedShipController extends CardController{
    private Model model;
    private AbandonedShip card;
    private int rewardAccepted;

    public AbandonedShipController(Server server, AbandonedShip card) {
        super(server);
        model = Model.instance();
        this.card = card;
        this.rewardAccepted = 0;
    }

    @Override
    public void setRewardAccepted(int rewardAccepted){
        this.rewardAccepted = rewardAccepted;
    }

    @Override
    public void run() {
        try {
            Server.sendMessageToUser(model.getCardboard().getLeader().getUsername(), new EffectStartedMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        for (Player player : model.getCardboard().getOrderedPlayers()) {
            if(player.getBoard().countShipCrew() > card.getAstronautRequirement()){
                try{
                    Server.sendMessageToUser(player.getUsername(), new RewardMessage());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

                while(rewardAccepted == 0){
                    try {
                        if(model.getCardboard().getLosers().contains(player)) break;
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

                if(rewardAccepted == 1){
                    EffectContext ctx = new EffectContext();
                    ctx.setCardboard(model.getCardboard());
                    ctx.setTarget(player);
                    card.effect(ctx);

                    if(player.getBoard().countShipCrew() == 0) model.getCardboard().setLoser(player);

                    break;
                }
            }
        }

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
