package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Enums.CardType;
import it.polimi.galaxytrucker.Enums.Direction;

import java.util.HashMap;
import java.util.List;

public class MeteorSwarm extends Card{
    private List<HashMap<Direction, Boolean>> meteors;

    public MeteorSwarm(CardType type, String image, List<HashMap<Direction, Boolean>> meteors) {
        super(type,image);
        this.meteors = meteors;
    }

    @Override
    public void effect() {

    }

    public List<HashMap<Direction, Boolean>> getMeteors() {
        return meteors;
    }

    public void setMeteors(List<HashMap<Direction, Boolean>> meteors) {
        this.meteors = meteors;
    }
}
