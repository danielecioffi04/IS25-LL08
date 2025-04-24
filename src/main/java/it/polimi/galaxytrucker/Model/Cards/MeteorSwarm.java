package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.ArrayList;
import java.util.Random;

public class MeteorSwarm extends Card{
    private final ArrayList<Meteor> meteors;

    public MeteorSwarm(CardLevel lvl, Boolean learning, CardType type, String image, ArrayList<Meteor> meteors) {
        super(learning, type, image, lvl);
        this.meteors = meteors;
    }

    @Override
    public void effect(EffectContext ctx) {
        Random rand = new Random();
        int dice;

        for(Meteor meteor : meteors) {
            dice = rand.nextInt(11)+2;

            for(Player target : ctx.getCardboard().getPlayers()){
                target.getBoard().meteorHit(dice, meteor);
            }
        }
    }

    public ArrayList<Meteor> getMeteors() {
        return meteors;
    }

    @Override
    public String toString() {
        return "MeteorSwarm: " +
                "meteors=" + meteors +
                super.toString();
    }
}
