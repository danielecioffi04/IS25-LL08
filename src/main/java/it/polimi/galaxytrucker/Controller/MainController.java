package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Network.Server.Server;

public class MainController{
    private Server server;
    ConnectionController connectionController;
    ShipBuildingController shipBuildingController;

    public MainController(Server server){
        this.server = server;
        connectionController = ConnectionController.getInstance();


    }
}
