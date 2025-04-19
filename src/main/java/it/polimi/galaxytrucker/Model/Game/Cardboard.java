package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidUsernameException;

import java.util.ArrayList;

public class Cardboard {
    private ArrayList<Player> players;
    private ArrayList<Player> losers;
    private String image;
    private MatchType matchType;
    private int nPositions;
    private Player leader;

    public Cardboard(ArrayList<Player> players, MatchType matchType) {
        this.players.addAll(players);
        this.matchType = matchType;

        if(matchType == MatchType.LEARNING) {
            image = ""; //Inserire immagine carboardlearning
            nPositions = 18;
        }
        if(matchType == MatchType.LEVEL_TWO){
            image = "";
            nPositions = 24;
        }
    }

    public void incrementPosition(String username, int steps){
        Player target = findPlayer(username);
        boolean leader = (target == this.leader);

        for(int i=1 ; i<=steps ; i++){
            int count = 0;
            int currentPosition = target.getPosition();
            while(checkPosition((target.getPosition()+1) % nPositions) != null){
                if(leader){
                    Player loser = checkPosition(target.getPosition()+1);
                    losers.add(loser);
                    players.remove(loser);
                }
                count++;
                currentPosition++;
            }
            target.incrementPosition(count+1, nPositions);
        }
    }

    public void decrementPosition(String username, int steps){
        Player target = findPlayer(username);
        boolean leader = (target == this.leader);

        for(int i=1 ; i<=steps ; i++){
            int count = 0;
            int currentPosition = target.getPosition();
            while(checkPosition((target.getPosition()-1) % nPositions) != null){
                if(leader){
                    Player newLeader = checkPosition(target.getPosition()-1);
                    this.leader = newLeader;
                }
                count++;
                currentPosition--;
            }
            target.decrementPosition(count+1, nPositions);
        }
    }

    public Player findPlayer(String username){
        for(Player p : players){
            if(p.getUsername().equals(username)){
                return p;
            }
        }
        throw new InvalidUsernameException();
    }

    private Player checkPosition(int position){
        for(Player p : players){
            if(p.getPosition() == position) return p;
        }

        return null;
    }
}
