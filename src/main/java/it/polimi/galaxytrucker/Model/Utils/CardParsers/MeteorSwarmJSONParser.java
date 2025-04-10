package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Enums.CardLevel;
import it.polimi.galaxytrucker.Enums.CardType;
import it.polimi.galaxytrucker.Enums.Direction;
import it.polimi.galaxytrucker.Enums.MeteorType;
import it.polimi.galaxytrucker.Model.Cards.CombatZone;
import it.polimi.galaxytrucker.Model.Cards.MeteorSwarm;
import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;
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

    public static ArrayList<MeteorSwarm> parse() throws Exception {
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

    private static ArrayList<Meteor> parseMeteors(JSONObject obj) throws Exception {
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
                default -> throw new Exception("Invalid Direction in JSON");
            };

            Meteor meteor = new Meteor(direction, MeteorType.ASTEROID, jsonMeteors.getJSONObject(i).getBoolean("big"));

            result.add(meteor);
        }

        return result;
    }
}
