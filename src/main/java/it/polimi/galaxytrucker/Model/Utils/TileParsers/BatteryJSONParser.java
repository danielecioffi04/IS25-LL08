package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.BatteryComponent;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

public class BatteryJSONParser {
    private static final JSONTokener tokener = new JSONTokener(CannonJSONParser.class.getResourceAsStream("/JSON/Tiles/Batteries.json"));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<BatteryComponent> parse() throws Exception {
        ArrayList<BatteryComponent> batteries  = new ArrayList<>();

        JSONArray jsonBatteries = root.getJSONArray("Batteries");

        for(int i=0 ; i< jsonBatteries.length() ; i++){
            HashMap<String, Object> tileAttributes = TileParser.parseTileAttributes(jsonBatteries.getJSONObject(i));

            int n_slots = jsonBatteries.getJSONObject(i).getInt("n_slots");

            BatteryComponent currentBattery = new BatteryComponent(
                    new Connector((int) tileAttributes.get("right"), null),
                    new Connector((int) tileAttributes.get("left"), null),
                    new Connector((int) tileAttributes.get("top"), null),
                    new Connector((int) tileAttributes.get("bottom"), null),
                    n_slots,
                    "/Images/Tiles/GT-new_tiles_16_for web" +(String)tileAttributes.get("image")
            );

            batteries.add(currentBattery);
        }

        return batteries;
    }
}
