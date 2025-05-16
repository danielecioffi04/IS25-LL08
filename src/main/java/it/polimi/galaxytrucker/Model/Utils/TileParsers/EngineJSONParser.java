package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Enums.CannonEngineType;
import it.polimi.galaxytrucker.Model.Tiles.Engine;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.InvalidJSONCannonEngineTypeException;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of Engines
 */
public class EngineJSONParser{
    private static final JSONTokener tokener = new JSONTokener(EngineJSONParser.class.getResourceAsStream(TileParser.getTilePath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<Engine> parse() throws JSONParsingException {
        ArrayList<Engine> engines = new ArrayList<>();

        JSONArray jsonEngines = root.getJSONArray("Engines");

        for(int i = 0; i< jsonEngines.length() ; i++){
            HashMap<String, Object> tileAttributes = TileParser.parseTileAttributes(jsonEngines.getJSONObject(i));

            String cannonStringType = jsonEngines.getJSONObject(i).getString("engineType");
            CannonEngineType engineType;
            if(cannonStringType.equals("single")) engineType = CannonEngineType.SINGLE;
            else if(cannonStringType.equals("double")) engineType = CannonEngineType.DOUBLE;
            else throw new InvalidJSONCannonEngineTypeException();

            engines.add(new Engine(
                    new Connector((int)tileAttributes.get("right"), null),
                    new Connector((int)tileAttributes.get("left"), null),
                    new Connector((int)tileAttributes.get("top"), null),
                    new Connector((int)tileAttributes.get("bottom"), null),
                    engineType,
                    (String)tileAttributes.get("image")
            ));
        }

        return engines;
    }
}
