package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Cards.AbandonedStation;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.InvalidJSONCardLvlException;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of AbandonedStations
 */
public class AbandonedStationsJSONParser {
    private static final JSONTokener tokener = new JSONTokener(AbandonedStationsJSONParser.class.getResourceAsStream(CardParser.getCardPath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<AbandonedStation> parse() throws JSONParsingException {
        ArrayList<AbandonedStation> stations = new ArrayList<>();

        JSONArray jsonStations = root.getJSONArray("AbandonedStations");

        for(int i = 0; i< jsonStations.length() ; i++){
            HashMap<String, Object> cardAttributes = CardParser.parseCardAttributes(jsonStations.getJSONObject(i));

            int astronautRequirement = jsonStations.getJSONObject(i).getInt("astronautRequirement");
            int daysPenalty = jsonStations.getJSONObject(i).getInt("daysPenalty");
            HashMap<Color, Integer> reward = new HashMap<>();

            JSONObject jsonBoxes = jsonStations.getJSONObject(i).getJSONObject("reward");
            reward.put(Color.GREEN, jsonBoxes.getInt("green"));
            reward.put(Color.YELLOW, jsonBoxes.getInt("yellow"));
            reward.put(Color.BLUE, jsonBoxes.getInt("blue"));
            reward.put(Color.RED, jsonBoxes.getInt("red"));

            AbandonedStation currentStation = new AbandonedStation(
                    (CardLevel) cardAttributes.get("level"),
                    (boolean) cardAttributes.get("learning"),
                    (String) cardAttributes.get("image"),
                    CardType.ABANDONED_STATION,
                    astronautRequirement,
                    daysPenalty,
                    reward
            );

            stations.add(currentStation);
        }

        return stations;
    }
}
