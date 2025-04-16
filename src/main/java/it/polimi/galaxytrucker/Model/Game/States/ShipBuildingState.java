package it.polimi.galaxytrucker.Model.Game.States;

import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Game.*;

import java.util.ArrayList;

public class ShipBuildingState extends State{
    private Hourglass hourglass;

    public ShipBuildingState(MatchType matchType){
        super();
        hourglass = Hourglass.getInstance();
    }

    public Hourglass getHourglass() {
        return hourglass;
    }

    /**
     * Changes current FSM state to "FixErrors"
     */
    @Override
    public void nextState() {
        getContext().setCurrentState(new FixErrorsState());
    }

    /**
     * function that returns true only if all the boards and starting positions are set
     * @return boolean value representing if the infos needed are ready or not
     */
    public boolean checkPlayerBoards() {
        for(Player p : getPlayers()){
            if(p.getBoard() == null || p.getPosition() == -404) return false;
        }
        return true;
    }

    /**
     *Ship Building phase.
     *When this method ends the server must send all the ships infos by invoking the setStartingPoint and setBoard methods
     *if they have not been sent within the hourglass time.
     */
    @Override
    public boolean activity() {
        Thread thread = new Thread(hourglass);
        thread.start();

        while(!checkPlayerBoards() && thread.isAlive()){} //Waits for hourglass to finish or ends when all boards are ready before time runs out
        System.out.println("ship phase ended!");
        nextState();
        return checkPlayerBoards();
    }
}
