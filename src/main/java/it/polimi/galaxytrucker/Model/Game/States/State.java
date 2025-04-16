package it.polimi.galaxytrucker.Model.Game.States;

import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Model.Game.TileDeck;

import java.util.ArrayList;

/**
 * Abstract State class
 */
public abstract class State {
    private final Model context;
    private ArrayList<Player> players;

    public State() {
        this.context = Model.instance();
        this.players = Model.instance().getPlayers();
    }

    /**
     * Switches the context (Model) to next state
     */
    public abstract void nextState();

    /**
     * Activity that the current state needs to execute
     * @return result of the activity
     */
    public abstract boolean activity();

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public Model getContext() {
        return context;
    }
}
