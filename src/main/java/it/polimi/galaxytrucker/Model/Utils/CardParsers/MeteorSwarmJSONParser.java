package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Direction;
import it.polimi.galaxytrucker.Model.Enums.MeteorType;
import it.polimi.galaxytrucker.Model.Cards.MeteorSwarm;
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
 * Class with static method parse that reads from JSON and creates an arraylist of MeteorSwarm
 */
public class MeteorSwarmJSONParser {
    private static final JSONTokener tokener = new JSONTokener(MeteorSwarm.class.getResourceAsStream(CardParser.getCardPath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<MeteorSwarm> parse() throws JSONParsingException {
        ArrayList<MeteorSwarm> meteorSwarms = new ArrayList<>();

        JSONArray jsonMSs = root.getJSONArray("MeteorSwarms");

        for(int i = 0; i< jsonMSs.length() ; i++){
            HashMap<String, Object> cardAttributes = CardParser.parseCardAttributes(jsonMSs.getJSONObject(i));
            ArrayList<Meteor> meteors = MeteorSwarmJSONParser.parseMeteors(jsonMSs.getJSONObject(i));

            MeteorSwarm currentMS = new MeteorSwarm(
                    (CardLevel) cardAttributes.get("level"),
                    (boolean) cardAttributes.get("learning"),
                    CardType.METEOR_SWARM,
                    (String) cardAttributes.get("image"),
                    meteors
            );

            meteorSwarms.add(currentMS);
        }

        return meteorSwarms;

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
