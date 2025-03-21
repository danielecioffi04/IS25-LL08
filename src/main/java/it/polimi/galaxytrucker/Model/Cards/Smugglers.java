package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Enums.CardType;
import it.polimi.galaxytrucker.Enums.PenaltyRequirement;

public class Smugglers extends Card{
    private final int firepowerRequirement;
    private final int boxPenalty;
    private final int daysPenalty;

    public Smugglers(CardType type, String image, int firepowerRequirement, int boxPenalty, int daysPenalty) {
        super(type, image);
        this.firepowerRequirement = firepowerRequirement;
        this.boxPenalty = boxPenalty;
        this.daysPenalty = daysPenalty;
    }

    @Override
    public void effect() {

    }

    public int getFirepowerRequirement() {
        return firepowerRequirement;
    }

    public int getBoxPenalty() {
        return boxPenalty;
    }

    public int getDaysPenalty() {
        return daysPenalty;
    }
}
