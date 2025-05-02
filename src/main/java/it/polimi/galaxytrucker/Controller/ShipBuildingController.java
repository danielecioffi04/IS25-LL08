package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Network.Server.Server;

public class ShipBuildingController extends Controller{
    private static ShipBuildingController instance;
    private Model model;
    private boolean shipPhaseEnded = false;

    private ShipBuildingController(Server server) {
        super(server);
        model = Model.instance(ConnectionController.getInstance().getMatchType(), Server.getPlayerInfos());
    }

    public static ShipBuildingController getInstance(Server server) {
        if(instance == null) instance = new ShipBuildingController(server);
        return instance;
    }

    public static ShipBuildingController getInstance(){
        return instance;
    }

    public Model getModel() {
        return model;
    }

    public boolean isShipPhaseEnded() {
        return shipPhaseEnded;
    }
}
