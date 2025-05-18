package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Enums.CannonEngineType;
import it.polimi.galaxytrucker.Model.Tiles.Cannon;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.InvalidJSONCannonEngineTypeException;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of Cannons
 */
public class CannonJSONParser{
    private static final JSONTokener tokener = new JSONTokener(CannonJSONParser.class.getResourceAsStream(TileParser.getTilePath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<Cannon> parse() throws JSONParsingException {
        ArrayList<Cannon> cannons = new ArrayList<>();

        JSONArray jsonCannons = root.getJSONArray("Cannons");

        for(int i=0 ; i< jsonCannons.length() ; i++){
            HashMap<String, Object> tileAttributes = TileParser.parseTileAttributes(jsonCannons.getJSONObject(i));

            String cannonStringType = jsonCannons.getJSONObject(i).getString("cannonType");
            CannonEngineType cannonType;
            if(cannonStringType.equals("single")) cannonType = CannonEngineType.SINGLE;
            else if(cannonStringType.equals("double")) cannonType = CannonEngineType.DOUBLE;
            else throw new InvalidJSONCannonEngineTypeException();

            Cannon currentCannon = new Cannon(
                    new Connector((int) tileAttributes.get("right"), null),
                    new Connector((int) tileAttributes.get("left"), null),
                    new Connector((int) tileAttributes.get("top"), null),
                    new Connector((int) tileAttributes.get("bottom"), null),
                    cannonType,
                    (String)tileAttributes.get("image")
            );

            cannons.add(currentCannon);
        }

        return cannons;
    }
}
