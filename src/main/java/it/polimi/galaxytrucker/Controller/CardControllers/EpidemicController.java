package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.Controller;
import it.polimi.galaxytrucker.Model.Cards.Epidemic;
import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Network.Server.Server;

public class EpidemicController extends Controller implements Runnable{
    private final Epidemic card;
    private final Model model;

    public EpidemicController(Server server, Epidemic card) {
        super(server);
        this.card = card;
        model = Model.instance();
    }

    @Override
    public void run() {
        EffectContext ctx = new EffectContext();
        ctx.setCardboard(model.getCardboard());
        card.effect(ctx);
    }
}
