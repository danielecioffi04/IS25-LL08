package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Cards.Slavers;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.InvalidJSONCardLvlException;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of Slavers
 */
public class SlaversJSONParser {
    private static final JSONTokener tokener = new JSONTokener(SlaversJSONParser.class.getResourceAsStream(CardParser.getCardPath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<Slavers> parse() throws JSONParsingException {
        ArrayList<Slavers> slavers = new ArrayList<>();

        JSONArray jsonSlavers = root.getJSONArray("Slavers");


        for(int i = 0; i< jsonSlavers.length() ; i++){
            HashMap<String, Object> cardAttributes = CardParser.parseCardAttributes(jsonSlavers.getJSONObject(i));

            int firepowerRequirement = jsonSlavers.getJSONObject(i).getInt("firepowerRequirement");
            int astronautPenalty = jsonSlavers.getJSONObject(i).getInt("astronautPenalty");
            int daysPenalty = jsonSlavers.getJSONObject(i).getInt("positionPenalty");
            int reward = jsonSlavers.getJSONObject(i).getInt("reward");

            Slavers currentSlavers = new Slavers(
                    (CardLevel) cardAttributes.get("level"),
                    (boolean) cardAttributes.get("learning"),
                    CardType.SLAVERS,
                    (String) cardAttributes.get("image"),
                    firepowerRequirement,
                    astronautPenalty,
                    daysPenalty,
                    reward
            );

            slavers.add(currentSlavers);
        }

        return slavers;
    }
}
