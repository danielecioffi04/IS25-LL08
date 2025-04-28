package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Cards.Planets;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.InvalidJSONCardLvlException;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of Planets
 */
public class PlanetsJSONParser {
    private static final JSONTokener tokener = new JSONTokener(PlanetsJSONParser.class.getResourceAsStream(CardParser.getCardPath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<Planets> parse() throws JSONParsingException {
        ArrayList<Planets> planets = new ArrayList<>();

        JSONArray jsonPlanets = root.getJSONArray("Planets");

        for(int i = 0; i< jsonPlanets.length() ; i++){
            HashMap<String, Object> cardAttributes = CardParser.parseCardAttributes(jsonPlanets.getJSONObject(i));
            ArrayList<HashMap<Color, Integer>> planetInfos = PlanetsJSONParser.parsePlanets(jsonPlanets.getJSONObject(i));
            int daysPenalty = jsonPlanets.getJSONObject(i).getInt("positionPenalty");

            Planets currentPlanet = new Planets(
                    (CardLevel) cardAttributes.get("level"),
                    (boolean) cardAttributes.get("learning"),
                    CardType.PLANET,
                    (String) cardAttributes.get("image"),
                    planetInfos,
                    daysPenalty
            );

            planets.add(currentPlanet);
        }

        return planets;

    }

    private static ArrayList<HashMap<Color, Integer>> parsePlanets(JSONObject obj){
        ArrayList<HashMap<Color, Integer>> result = new ArrayList<>();

        JSONArray jsonPlanets = obj.getJSONArray("planets");

        for(int i=0 ; i<jsonPlanets.length() ; i++){
            HashMap<Color, Integer> boxes = new HashMap<>();

            boxes.put(Color.RED, jsonPlanets.getJSONObject(i).getInt("red"));
            boxes.put(Color.BLUE, jsonPlanets.getJSONObject(i).getInt("blue"));
            boxes.put(Color.YELLOW, jsonPlanets.getJSONObject(i).getInt("yellow"));
            boxes.put(Color.GREEN, jsonPlanets.getJSONObject(i).getInt("green"));

            result.add(boxes);
        }


        return result;
    }
}
