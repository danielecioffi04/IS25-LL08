package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Enums.CardType;
import it.polimi.galaxytrucker.Enums.Color;

import java.util.HashMap;
import java.util.List;

public class Planet extends Card{
    private final List<HashMap<Color, Integer>> boxes;
    private final int positionPenalty;

    public Planet(CardType type, String image, List<HashMap<Color, Integer>> boxes, int positionPenalty) {
        super(type, image);
        this.boxes = boxes;
        this.positionPenalty = positionPenalty;
    }

    @Override
    public void effect() {

    }
}
