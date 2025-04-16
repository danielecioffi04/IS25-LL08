package it.polimi.galaxytrucker.Model.Game.States;

import it.polimi.galaxytrucker.Model.Game.Player;

public class FixErrorsState extends State{
    @Override
    public void nextState() {

    }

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
        return false;
    }
}
