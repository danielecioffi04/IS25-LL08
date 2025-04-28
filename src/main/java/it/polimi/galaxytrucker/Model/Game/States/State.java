package it.polimi.galaxytrucker.Model.Game.States;

import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.ArrayList;

/**
 * Abstract State class
 */
public abstract class State {
    private final Model model;

    public State(){
        model = Model.instance();
    }

    /**
     * Switches the context (Model) to next state
     */
    public abstract void nextState();

    /**
     * Activity that the current state needs to execute
     * @return result of the handleAction
     */
    public abstract boolean handleAction();

    public Model getModel() {
        return model;
    }
}
