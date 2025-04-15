package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidConnectorTypeException;
import it.polimi.galaxytrucker.Model.Tiles.BatteryComponent;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.InvalidBatterySlotsException;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of Batteries
 */
public class BatteryJSONParser {
    private static final JSONTokener tokener = new JSONTokener(BatteryJSONParser.class.getResourceAsStream(TileParser.getTilePath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<BatteryComponent> parse() throws JSONParsingException {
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
                    (String)tileAttributes.get("image")
            );

            batteries.add(currentBattery);
        }

        return batteries;
    }
}
