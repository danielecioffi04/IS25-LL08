package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import org.json.JSONObject;

import java.util.HashMap;

/**
 * Class with static method that parses all the common attribuyes between all the cards
 */
public class TileParser {
    private static final String tilePath = "/JSON/Tiles.json";

    static HashMap<String, Object> parseTileAttributes(JSONObject obj){
        HashMap<String, Object> attributes = new HashMap<>();

        attributes.put("right", obj.getInt("right"));
        attributes.put("left", obj.getInt("left"));
        attributes.put("top", obj.getInt("top"));
        attributes.put("bottom", obj.getInt("bottom"));
        attributes.put("image", "/Images/Tiles/GT-new_tiles_16_for web" + obj.getString("image"));

        return attributes;
    };

    public static String getTilePath(){
        return tilePath;
    }

    private TileParser(){};
}
