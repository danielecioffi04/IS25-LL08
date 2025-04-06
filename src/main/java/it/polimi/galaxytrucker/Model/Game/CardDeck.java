package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Cards.Card;
import it.polimi.galaxytrucker.Model.Utils.CardParsers.*;

import java.util.ArrayList;

public class CardDeck {
    private ArrayList<Card> cards;

    public CardDeck() throws Exception {
        cards.addAll(AbandonedShipsJSONParser.parse());
        cards.addAll(AbandonedStationsJSONParser.parse());
        cards.addAll(CombatZonesJSONParser.parse());
        cards.addAll(MeteorSwarmJSONParser.parse());
        cards.addAll(PiratesJSONParser.parse());
        cards.addAll(PlanetsJSONParser.parse());
        cards.addAll(SlaversJSONParser.parse());
        cards.addAll(SmugglersJSONParser.parse());
        //Add open space, epidemic etc...
    }
}
