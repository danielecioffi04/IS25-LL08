package it.polimi.galaxytrucker.Model.Utils.CardParsers;

import it.polimi.galaxytrucker.Model.Cards.CombatZone;
import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;
import it.polimi.galaxytrucker.Model.Cards.Utils.Penalty;
import it.polimi.galaxytrucker.Model.Enums.*;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.*;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of CombatZones
 */
public class CombatZonesJSONParser {
    private static final JSONTokener tokener = new JSONTokener(CombatZonesJSONParser.class.getResourceAsStream(CardParser.getCardPath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<CombatZone> parse() throws InvalidJSONCardLvlException {
        ArrayList<CombatZone> combatZones = new ArrayList<>();

        JSONArray jsonCZs = root.getJSONArray("CombatZones");

        for(int i = 0; i< jsonCZs.length() ; i++){
            HashMap<String, Object> cardAttributes = CardParser.parseCardAttributes(jsonCZs.getJSONObject(i));

            HashMap<PenaltyRequirement, Penalty> penalties = parsePenalties(jsonCZs.getJSONObject(i));

            CombatZone currentCZ = new CombatZone(
                    (CardLevel) cardAttributes.get("level"),
                    (boolean) cardAttributes.get("learning"),
                    (String) cardAttributes.get("image"),
                    CardType.COMBAT_ZONE,
                    penalties
            );

            combatZones.add(currentCZ);
        }

        return combatZones;

    }

    private static HashMap<PenaltyRequirement, Penalty> parsePenalties(JSONObject obj) throws JSONParsingException {
        HashMap<PenaltyRequirement, Penalty> result = new HashMap<>();

        JSONArray jsonPenalties = obj.getJSONArray("penalties");

        for(int i=0 ; i<jsonPenalties.length() ; i++){
            Penalty penalty;

            PenaltyRequirement penaltyRequirement;
            PenaltyEffect penaltyEffect;
            String jsonPenaltyRequirement = jsonPenalties.getJSONObject(i).getString("penaltyRequirement");
            String jsonPenaltyEffect = jsonPenalties.getJSONObject(i).getString("penaltyEffect");

            penaltyEffect = switch (jsonPenaltyEffect) {
                case "position" -> PenaltyEffect.POSITION;
                case "astronauts" -> PenaltyEffect.ASTRONAUTS;
                case "meteors" -> PenaltyEffect.METEORS;
                case "boxes" -> PenaltyEffect.BOXES;
                default -> throw new InvalidJSONPenaltyEffectException();
            };

            penaltyRequirement = switch (jsonPenaltyRequirement) {
                case "astronauts" -> PenaltyRequirement.ASTRONAUTS;
                case "firepower" -> PenaltyRequirement.FIREPOWER;
                case "engine" -> PenaltyRequirement.ENGINE_POWER;
                default -> throw new InvalidJSONPenaltyRequirementException();
            };

            if(penaltyEffect == PenaltyEffect.METEORS){
                ArrayList<Meteor> meteors = parseMeteors(jsonPenalties.getJSONObject(i));
                penalty = new Penalty(penaltyEffect, meteors);
            }
            else{
                penalty = new Penalty(penaltyEffect, jsonPenalties.getJSONObject(i).getInt("value"));
            }

            result.put(penaltyRequirement, penalty);
        }

        return result;
    }

    private static ArrayList<Meteor> parseMeteors(JSONObject obj) throws InvalidJSONDirectionException {
        ArrayList<Meteor> result = new ArrayList<>();

        JSONArray jsonMeteors = obj.getJSONArray("meteors");

        for(int i=0 ; i<jsonMeteors.length() ; i++){
            Direction direction;
            String jsonDirection = jsonMeteors.getJSONObject(i).getString("direction");
            boolean big = jsonMeteors.getJSONObject(i).getBoolean("big");

            direction = switch (jsonDirection) {
                case "up" -> Direction.UP;
                case "down" -> Direction.DOWN;
                case "left" -> Direction.LEFT;
                case "right" -> Direction.RIGHT;
                default -> throw new InvalidJSONDirectionException();
            };

            Meteor currentMeteor = new Meteor(direction, MeteorType.METEOR, big);

            result.add(currentMeteor);
        }

        return result;
    }
}
