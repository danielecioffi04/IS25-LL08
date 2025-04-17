package it.polimi.galaxytrucker.Model.Game.States;

import it.polimi.galaxytrucker.Model.Game.Player;

public class FixErrorsState extends State{
    @Override
    public void nextState() {

    }

    /**
     * Methods that manages the phase in which players have to fix their errors
     * Checks every second if all the errors have been fixed
     * While this method is running the players will send server the changes to
     * apply to their ships. Once all errors are removed the game can move on
     */
    @Override
    public boolean activity() {
        boolean ok = false;
        while(!ok){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            ok = true;
            for(Player p : getPlayers()){
                if(p.getBoard().checkErrors()) ok = false;
            }
        }
        return true;
    }
}
