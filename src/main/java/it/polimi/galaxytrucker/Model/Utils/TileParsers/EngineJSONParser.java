package it.polimi.galaxytrucker.Model.Utils.TileParsers;
import it.polimi.galaxytrucker.Enums.CannonEngineType;
import it.polimi.galaxytrucker.Model.Tiles.Engine;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.json.*;

import java.util.ArrayList;
import java.util.HashMap;

public class EngineJSONParser{
    private static final JSONTokener tokener = new JSONTokener(CannonJSONParser.class.getResourceAsStream("/JSON/Tiles/Engines.json"));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<Engine> parse() throws Exception {
        ArrayList<Engine> engines = new ArrayList<>();

        JSONArray jsonEngines = root.getJSONArray("Engines");

        for(int i = 0; i< jsonEngines.length() ; i++){
            HashMap<String, Object> tileAttributes = TileParser.parseTileAttributes(jsonEngines.getJSONObject(i));

            String cannonStringType = jsonEngines.getJSONObject(i).getString("engineType");
            CannonEngineType engineType;
            if(cannonStringType.equals("single")) engineType = CannonEngineType.SINGLE;
            else if(cannonStringType.equals("double")) engineType = CannonEngineType.DOUBLE;
            else throw new Exception("Invalid CannonEngineType in Engines.JSON");

            engines.add(new Engine(
                    new Connector((int)tileAttributes.get("right"), null),
                    new Connector((int)tileAttributes.get("left"), null),
                    new Connector((int)tileAttributes.get("top"), null),
                    new Connector((int)tileAttributes.get("bottom"), null),
                    engineType,
                    "/Images/Tiles/GT-new_tiles_16_for web" +(String)tileAttributes.get("image")
            ));
        }

        return engines;
    }
}
