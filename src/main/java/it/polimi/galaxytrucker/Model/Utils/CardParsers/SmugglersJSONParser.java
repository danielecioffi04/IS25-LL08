package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Cards.Smugglers;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.InvalidJSONCardLvlException;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of Smugglers
 */
public class SmugglersJSONParser {
    private static final JSONTokener tokener = new JSONTokener(SmugglersJSONParser.class.getResourceAsStream(CardParser.getCardPath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<Smugglers> parse() throws JSONParsingException {
        ArrayList<Smugglers> smugglers = new ArrayList<>();

        JSONArray jsonSmugglers = root.getJSONArray("Smugglers");

        for(int i = 0; i< jsonSmugglers.length() ; i++){
            HashMap<String, Object> cardAttributes = CardParser.parseCardAttributes(jsonSmugglers.getJSONObject(i));

            int firepowerRequirement = jsonSmugglers.getJSONObject(i).getInt("firepowerRequirement");
            int daysPenalty = jsonSmugglers.getJSONObject(i).getInt("daysPenalty");
            int boxPenalty = jsonSmugglers.getJSONObject(i).getInt("boxPenalty");
            HashMap<Color, Integer> reward = new HashMap<>();

            JSONObject jsonBoxes = jsonSmugglers.getJSONObject(i).getJSONObject("reward");
            reward.put(Color.GREEN, jsonBoxes.getInt("green"));
            reward.put(Color.YELLOW, jsonBoxes.getInt("yellow"));
            reward.put(Color.BLUE, jsonBoxes.getInt("blue"));
            reward.put(Color.RED, jsonBoxes.getInt("red"));

            Smugglers currentSmugglers = new Smugglers(
                    (CardLevel) cardAttributes.get("level"),
                    (boolean) cardAttributes.get("learning"),
                    CardType.SMUGGLERS,
                    (String) cardAttributes.get("image"),
                    firepowerRequirement,
                    boxPenalty,
                    daysPenalty,
                    reward
            );

            smugglers.add(currentSmugglers);
        }

        return smugglers;
    }
}
