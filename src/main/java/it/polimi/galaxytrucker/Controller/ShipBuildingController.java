package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.util.HashMap;

public class ShipBuildingController extends Controller{
    Model model;

    public ShipBuildingController(Server server, MatchType matchType, HashMap<String, Color> playerColors) throws Exception {
        super(server);
        model = Model.instance(null, null);
    }
}
