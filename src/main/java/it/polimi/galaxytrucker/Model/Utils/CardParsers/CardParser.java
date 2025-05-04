package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.InvalidJSONCardLvlException;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONObject;

import java.util.HashMap;
/**
 * Class with static method that parses all the common attributes between all the cards
 */
public class CardParser {
    private static final String cardPath = "/JSON/Cards.json";

    static HashMap<String, Object> parseCardAttributes(JSONObject obj) throws JSONParsingException {
        HashMap<String, Object> attributes = new HashMap<>();
        attributes.put("learning", obj.getBoolean("learning"));

        CardLevel level;
        int intLevel = obj.getInt("level");
        if(intLevel == 1) level = CardLevel.one;
        else if(intLevel == 2) level = CardLevel.two;
        else throw new InvalidJSONCardLvlException();

        String image;
        String jsonImage = obj.getString("image");
        if(level == CardLevel.one) image = "/Images/Cards/GT-cards_I_IT_"+jsonImage;
        else image = "/Images/CardsGT-cards_II_IT_"+jsonImage;

        attributes.put("level", level);
        attributes.put("image", image);

        return attributes;
    }

    public static String getCardPath(){
        return cardPath;
    }
}
