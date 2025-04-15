package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidConnectorTypeException;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.InvalidLifeSupportColorException;
import it.polimi.galaxytrucker.Model.Tiles.LifeSupportSystem;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of LifeSupports
 */
public class LifeSupportJSONParser {
    private static final JSONTokener tokener = new JSONTokener(LifeSupportJSONParser.class.getResourceAsStream(TileParser.getTilePath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<LifeSupportSystem> parse() throws JSONParsingException {
        ArrayList<LifeSupportSystem> lifeSupports = new ArrayList<>();

        JSONArray jsonLifeSupports = root.getJSONArray("LifeSupports");

        for(int i = 0; i< jsonLifeSupports.length() ; i++){
            HashMap<String, Object> tileAttributes = TileParser.parseTileAttributes(jsonLifeSupports.getJSONObject(i));

            Color lifeSupportColor;
            if(jsonLifeSupports.getJSONObject(i).getString("color").equals("yellow")) lifeSupportColor = Color.YELLOW;
            else if(jsonLifeSupports.getJSONObject(i).getString("color").equals("purple")) lifeSupportColor = Color.PURPLE;
            else throw new InvalidLifeSupportColorException();

            LifeSupportSystem currentLifeSupport = new LifeSupportSystem(
                    new Connector((int) tileAttributes.get("right"), null),
                    new Connector((int) tileAttributes.get("left"), null),
                    new Connector((int) tileAttributes.get("top"), null),
                    new Connector((int) tileAttributes.get("bottom"), null),
                    lifeSupportColor,
                    (String)tileAttributes.get("image")
            );

            lifeSupports.add(currentLifeSupport);
        }

        return lifeSupports;
    }
}
