package it.polimi.galaxytrucker.Model.Utils.TileParsers;

import it.polimi.galaxytrucker.Model.Tiles.CargoHold;
import it.polimi.galaxytrucker.Model.Tiles.NormalCargoHold;
import it.polimi.galaxytrucker.Model.Tiles.SpecialCargoHold;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.InvalidJSONCarhoHoldTypeException;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class with static method parse that reads from JSON and creates an arraylist of CargoHolds
 */
public class CargoHoldJSONParser {
    private static final JSONTokener tokener = new JSONTokener(CargoHoldJSONParser.class.getResourceAsStream(TileParser.getTilePath()));
    private static final JSONObject root = new JSONObject(tokener);

    public static ArrayList<CargoHold> parse() throws JSONParsingException {
        ArrayList<CargoHold> cargoHolds = new ArrayList<>();

        JSONArray jsonCargos = root.getJSONArray("CargoHolds");

        for(int i=0 ; i< jsonCargos.length() ; i++){
            HashMap<String, Object> tileAttributes = TileParser.parseTileAttributes(jsonCargos.getJSONObject(i));

            String cargoType = jsonCargos.getJSONObject(i).getString("type");
            int n_slots = jsonCargos.getJSONObject(i).getInt("n_slots");
            CargoHold currentCargo;
            if(cargoType.equals("normal"))
                currentCargo = new NormalCargoHold(
                        new Connector((int) tileAttributes.get("right"), null),
                        new Connector((int) tileAttributes.get("left"), null),
                        new Connector((int) tileAttributes.get("top"), null),
                        new Connector((int) tileAttributes.get("bottom"), null),
                        n_slots,
                        (String) tileAttributes.get("image")
                );
            else if(cargoType.equals("special"))
                currentCargo = new SpecialCargoHold(
                        new Connector((int) tileAttributes.get("right"), null),
                        new Connector((int) tileAttributes.get("left"), null),
                        new Connector((int) tileAttributes.get("top"), null),
                        new Connector((int) tileAttributes.get("bottom"), null),
                        n_slots,
                        (String)tileAttributes.get("image")
                );
            else throw new InvalidJSONCarhoHoldTypeException();

            cargoHolds.add(currentCargo);
        }

        return cargoHolds;
    }
}
