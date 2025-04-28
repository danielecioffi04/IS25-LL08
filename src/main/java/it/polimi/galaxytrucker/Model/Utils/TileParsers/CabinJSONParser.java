package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.Cabin;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of Cabins
 */
public class CabinJSONParser {
    private static final JSONTokener tokener = new JSONTokener(CabinJSONParser.class.getResourceAsStream("/JSON/Tiles.json"));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<Cabin> parse() throws JSONParsingException {
        ArrayList<Cabin> cabins = new ArrayList<>();

        JSONArray jsonCabins = root.getJSONArray("Cabins");

        for(int i=0 ; i< jsonCabins.length() ; i++){
            HashMap<String, Object> tileAttributes = TileParser.parseTileAttributes(jsonCabins.getJSONObject(i));

            Cabin currentCabin = new Cabin(
                    new Connector((int) tileAttributes.get("right"), null),
                    new Connector((int) tileAttributes.get("left"), null),
                    new Connector((int) tileAttributes.get("top"), null),
                    new Connector((int) tileAttributes.get("bottom"), null),
                    (String)tileAttributes.get("image")
            );

            cabins.add(currentCabin);
        }

        return cabins;
    }
}
