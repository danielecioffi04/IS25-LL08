package it.polimi.galaxytrucker.Model.Game.States;

import it.polimi.galaxytrucker.Model.Game.Player;

import java.util.ArrayList;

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
                System.out.println("Checking "+p.getUsername()+" board");
                if(!p.getBoard().checkErrors()) ok = false;
            }
        }
        return true;
    }

    /**
     * Server invokes this method before activity() so the server can send messages to the players to fix their errors,
     * only when the messages are sent the server invokes activity()
     * @return
     */
    public ArrayList<String> getErrors() {
        ArrayList<String> playersWithErrors = new ArrayList<>();
        for(Player p : getPlayers()){
            if(!p.getBoard().checkErrors()) playersWithErrors.add(p.getUsername());
        }

        return playersWithErrors;
    }
}
