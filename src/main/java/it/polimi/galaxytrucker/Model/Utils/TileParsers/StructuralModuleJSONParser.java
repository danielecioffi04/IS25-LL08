package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.StructuralModule;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

public class StructuralModuleJSONParser {
    private static final JSONTokener tokener = new JSONTokener(CannonJSONParser.class.getResourceAsStream("/JSON/Tiles/StructuralModules.json"));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<StructuralModule> parse() throws Exception {
        ArrayList<StructuralModule> structuralModules = new ArrayList<>();

        JSONArray jsonStructuralModules = root.getJSONArray("StructuralModules");

        for(int i = 0; i< jsonStructuralModules.length() ; i++){
            HashMap<String, Object> tileAttributes = TileParser.parseTileAttributes(jsonStructuralModules.getJSONObject(i));

            StructuralModule currentSM = new StructuralModule(
                    new Connector((int) tileAttributes.get("right"), null),
                    new Connector((int) tileAttributes.get("left"), null),
                    new Connector((int) tileAttributes.get("top"), null),
                    new Connector((int) tileAttributes.get("bottom"), null),
                    "/Images/Tiles/GT-new_tiles_16_for web" +(String)tileAttributes.get("image")
            );

            structuralModules.add(currentSM);
        }

        return structuralModules;
    }
}
