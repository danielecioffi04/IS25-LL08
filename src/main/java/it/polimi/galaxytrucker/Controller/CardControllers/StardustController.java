package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.Controller;
import it.polimi.galaxytrucker.Controller.MidGameController;
import it.polimi.galaxytrucker.Model.Cards.Stardust;
import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.UpdatePositionsMessage;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;

/**
 * StardustController is responsible for managing the behavior of the Stardust card effect
 * in the game. It executes its logic in a separate thread by implementing the Runnable interface.
 * This controller communicates with the central game model and updates the state of the game
 * based on the effect applied by the Stardust card.
 */
public class StardustController extends Controller implements Runnable {
    private final Model model;
    private final Stardust card;

    public StardustController(Server server, Stardust card) {
        super(server);
        this.model = Model.instance();
        this.card = card;
    }

    @Override
    public void run() {
        EffectContext ctx = new EffectContext();
        ctx.setCardboard(model.getCardboard());
        card.effect(ctx);
        try {
            MidGameController.getInstance().updatePositions();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
