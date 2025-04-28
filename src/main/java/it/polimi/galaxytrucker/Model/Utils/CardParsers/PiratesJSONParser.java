package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Direction;
import it.polimi.galaxytrucker.Model.Enums.MeteorType;
import it.polimi.galaxytrucker.Model.Cards.Pirates;
import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.InvalidJSONCardLvlException;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.InvalidJSONDirectionException;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of Pirates
 */
public class PiratesJSONParser {
    private static final JSONTokener tokener = new JSONTokener(PiratesJSONParser.class.getResourceAsStream(CardParser.getCardPath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<Pirates> parse() throws JSONParsingException {
        ArrayList<Pirates> pirates = new ArrayList<>();

        JSONArray jsonPirates = root.getJSONArray("Pirates");


        for(int i = 0; i< jsonPirates.length() ; i++){
            HashMap<String, Object> cardAttributes = CardParser.parseCardAttributes(jsonPirates.getJSONObject(i));

            ArrayList<Meteor> meteors = PiratesJSONParser.parseMeteors(jsonPirates.getJSONObject(i));
            int firepowerRequirement = jsonPirates.getJSONObject(i).getInt("firepowerRequirement");
            int daysPenalty = jsonPirates.getJSONObject(i).getInt("daysPenalty");
            int reward = jsonPirates.getJSONObject(i).getInt("reward");

            Pirates currentPirates = new Pirates(
                    (CardLevel) cardAttributes.get("level"),
                    (boolean) cardAttributes.get("learning"),
                    CardType.PIRATES,
                    (String) cardAttributes.get("image"),
                    firepowerRequirement,
                    meteors,
                    reward,
                    daysPenalty
            );

            pirates.add(currentPirates);
        }

        return pirates;

    }



    private static ArrayList<Meteor> parseMeteors(JSONObject obj) throws InvalidJSONDirectionException {
        ArrayList<Meteor> result = new ArrayList<>();

        JSONArray jsonMeteors = obj.getJSONArray("meteors");

        for(int i=0 ; i<jsonMeteors.length() ; i++){
            Direction direction;
            String jsonDirection = jsonMeteors.getJSONObject(i).getString("direction");

            direction = switch (jsonDirection) {
                case "up" -> Direction.UP;
                case "down" -> Direction.DOWN;
                case "left" -> Direction.LEFT;
                case "right" -> Direction.RIGHT;
                default -> throw new InvalidJSONDirectionException();
            };

            Meteor meteor = new Meteor(direction, MeteorType.ASTEROID, jsonMeteors.getJSONObject(i).getBoolean("big"));

            result.add(meteor);
        }

        return result;
    }
}
