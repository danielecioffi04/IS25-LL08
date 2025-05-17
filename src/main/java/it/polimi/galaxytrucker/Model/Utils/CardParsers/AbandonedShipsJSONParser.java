package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Cards.AbandonedShip;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.InvalidJSONCardLvlException;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of AbandonedShips
 */
public class AbandonedShipsJSONParser {
    private static final JSONTokener tokener = new JSONTokener(AbandonedShipsJSONParser.class.getResourceAsStream(CardParser.getCardPath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<AbandonedShip> parse() throws JSONParsingException {
        ArrayList<AbandonedShip> ships = new ArrayList<>();

        JSONArray jsonShips = root.getJSONArray("AbandonedShips");

        for(int i=0 ; i<jsonShips.length() ; i++){
            HashMap<String, Object> cardAttributes = CardParser.parseCardAttributes(jsonShips.getJSONObject(i));

            int astronautRequirement = jsonShips.getJSONObject(i).getInt("astronautRequirement");
            int daysPenalty = jsonShips.getJSONObject(i).getInt("daysPenalty");
            int reward = jsonShips.getJSONObject(i).getInt("reward");

            AbandonedShip currentShip = new AbandonedShip(
                    (CardLevel) cardAttributes.get("level"),
                    (boolean) cardAttributes.get("learning"),
                    (String) cardAttributes.get("image"),
                    CardType.ABANDONED_SHIP,
                    astronautRequirement,
                    reward,
                    daysPenalty
            );

            ships.add(currentShip);
        }

        return ships;
    }
}
