package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Model.Cards.Epidemic;
import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.EffectEndedMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.EffectStartedMessage;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;

/**
 * The EpidemicController class is responsible for orchestrating the execution of the Epidemic card's effect
 * within the context of the game model. This class extends the abstract Controller class and implements the
 * Runnable interface to provide concurrent execution behavior.
 *
 * Responsibilities:
 * - Manages the execution of the Epidemic card effect.
 * - Integrates with the game's server and associated model.
 *
 * Key Concepts:
 * - Encapsulates the interaction between the server, the Epidemic card, and the game's data model.
 * - Runs the Epidemic card logic to influence the current state of the game via its effect mechanism.
 */
public class EpidemicController extends CardController{
    private final Epidemic card;
    private final Model model;

    public EpidemicController(Server server, Epidemic card) {
        super(server);
        this.card = card;
        model = Model.instance();
    }

    @Override
    public void run() {
        try {
            Server.sendMessageToUser(model.getCardboard().getLeader().getUsername(), new EffectStartedMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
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

        try {
            Server.sendMessageToUser(model.getCardboard().getLeader().getUsername(), new EffectEndedMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        setEffectEnded(true);
    }
}
