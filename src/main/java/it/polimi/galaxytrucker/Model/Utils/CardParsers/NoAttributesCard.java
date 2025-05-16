package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Cards.Card;
import it.polimi.galaxytrucker.Model.Cards.Epidemic;
import it.polimi.galaxytrucker.Model.Cards.OpenSpace;
import it.polimi.galaxytrucker.Model.Cards.Stardust;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;

import java.util.ArrayList;

/**
 * Class with static method that creates all the cards that don't need to be written in a JSON (i.e. open space that has no parameters)
 */
public class NoAttributesCard {
    public static ArrayList<Card> getCards(){
        ArrayList<Card> result = new ArrayList<>();
        result.add(new Epidemic(CardLevel.two, false, CardType.EPIDEMIC, "GT-cards_II_IT_015"));
        result.add(new Stardust(CardLevel.two, true, CardType.STARDUST, "GT-cards_II_IT_014"));
        result.addAll(NoAttributesCard.getOpenSpaceCards());

        return result;
    }

    private static ArrayList<OpenSpace> getOpenSpaceCards(){
        ArrayList<OpenSpace> result = new ArrayList<>();

        result.add(new OpenSpace(CardLevel.one, true, CardType.OPEN_SPACE, "GT-cards_I_IT_015"));
        for(int i=0 ; i<3 ; i++){
            result.add(new OpenSpace(CardLevel.one, false, CardType.OPEN_SPACE, "GT-cards_I_IT_015")); //Three level one cards
            result.add(new OpenSpace(CardLevel.two, false, CardType.OPEN_SPACE, "GT-cards_I_IT_015")); //Three level two cards
        }

        return result;
    }
}
