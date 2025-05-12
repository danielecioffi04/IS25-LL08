package it.polimi.galaxytrucker.Network.Messages.MidGameMessages;

import it.polimi.galaxytrucker.Network.Messages.Message;

import java.util.ArrayList;

public class ChoosePlanetMessage extends Message {
    private ArrayList<Integer> availablePlanets;

    public ChoosePlanetMessage(ArrayList<Integer> availablePlanets) {
        this.availablePlanets = availablePlanets;
    }

    public ArrayList<Integer> getAvailablePlanets() {
        return availablePlanets;
    }
}
