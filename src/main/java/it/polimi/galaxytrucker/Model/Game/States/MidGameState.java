package it.polimi.galaxytrucker.Model.Game.States;

import it.polimi.galaxytrucker.Model.Cards.Card;
import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Game.CardDeck;

public class MidGameState extends State{

    @Override
    public void nextState() {

    }

    @Override
    public boolean handleAction() {
        CardDeck cardDeck = getModel().getCardDeck();

        while(cardDeck.getTravelDeck().size() != 0){};

        return false;
    }
}
