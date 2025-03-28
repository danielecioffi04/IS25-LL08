package it.polimi.galaxytrucker.Model.Utils;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

public class TileParser {
    static HashMap<String, Object> parseTileAttributes(JSONObject obj){
        HashMap<String, Object> attributes = new HashMap<>();

        attributes.put("right", obj.getInt("right"));
        attributes.put("left", obj.getInt("left"));
        attributes.put("top", obj.getInt("top"));
        attributes.put("bottom", obj.getInt("bottom"));
        attributes.put("image", obj.getString("image"));

        return attributes;
    };

    private TileParser(){};
}
