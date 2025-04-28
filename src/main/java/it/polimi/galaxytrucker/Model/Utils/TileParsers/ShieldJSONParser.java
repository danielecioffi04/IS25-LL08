package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.Shield;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of Shields
 */
public class ShieldJSONParser {
    private static final JSONTokener tokener = new JSONTokener(ShieldJSONParser.class.getResourceAsStream(TileParser.getTilePath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<Shield> parse() throws JSONParsingException {
        ArrayList<Shield> shields = new ArrayList<>();

        JSONArray jsonShields = root.getJSONArray("Shields");

        for(int i = 0; i< jsonShields.length() ; i++){
            HashMap<String, Object> tileAttributes = TileParser.parseTileAttributes(jsonShields.getJSONObject(i));

            Shield currentShield = new Shield(
                    new Connector((int) tileAttributes.get("right"), null),
                    new Connector((int) tileAttributes.get("left"), null),
                    new Connector((int) tileAttributes.get("top"), null),
                    new Connector((int) tileAttributes.get("bottom"), null),
                    jsonShields.getJSONObject(i).getBoolean("right_protected"),
                    jsonShields.getJSONObject(i).getBoolean("left_protected"),
                    jsonShields.getJSONObject(i).getBoolean("top_protected"),
                    jsonShields.getJSONObject(i).getBoolean("bottom_protected"),
                    (String)tileAttributes.get("image")
            );

            shields.add(currentShield);
        }

        return shields;
    }
}
