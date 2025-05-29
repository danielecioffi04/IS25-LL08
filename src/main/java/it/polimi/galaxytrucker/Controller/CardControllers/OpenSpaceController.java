package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Model.Cards.OpenSpace;
import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.ChooseEngineMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.EffectEndedMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.EffectStartedMessage;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;
import java.util.HashMap;

/**
 * The OpenSpaceController class extends the Controller base class and implements the Runnable interface.
 * It is responsible for managing the phase of the game where the OpenSpace card effect is applied.
 * This controller ensures that all players perform necessary interactions and coordinates the effects
 * of the OpenSpace card on the game state.
 */
public class OpenSpaceController extends CardController{
    private Model model;
    private HashMap<Player, Boolean> selectionPhases;
    private OpenSpace card;

    public OpenSpaceController(Server server, OpenSpace card) {
        super(server);
        model = Model.instance();
        this.card = card;
        selectionPhases = new HashMap<>();
        for(Player p : model.getCardboard().getOrderedPlayers()){
            selectionPhases.put(p, false);
        }
    }

    @Override
    public void endSelection(Player player){
        selectionPhases.put(player, true);
    }

    @Override
    public void run() {
        try {
            Server.sendMessageToUser(model.getCardboard().getLeader().getUsername(), new EffectStartedMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        model.getCardboard().checkAndSetLosers();
        for(Player p : model.getCardboard().getOrderedPlayers()) {
            //invia message a p di scegliere motori
            try {
                Server.sendMessageToUser(p.getUsername(), new ChooseEngineMessage());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            while (!selectionPhases.get(p)) {
                if(model.getCardboard().getLosers().contains(p)) break;
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        EffectContext ctx = new EffectContext();
        ctx.setCardboard(model.getCardboard());

        card.effect(ctx);

        MidGameController midGameController = MidGameController.getInstance();
        try {
            model.getCardboard().checkAndSetLosers();
            midGameController.updatePositions();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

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

    private void deactivateEngines(){
        for(Player p : model.getCardboard().getOrderedPlayers()){
            p.getBoard().deactivateEngines();
        }
    }
}
