package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Enums.StartingPoint;
import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidStartingPoint;
import it.polimi.galaxytrucker.Model.Game.Exceptions.PlayerAlreadyInsertedInCardboardException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.concurrent.CopyOnWriteArrayList;

public class Cardboard {
    private static Cardboard instance;
    private CopyOnWriteArrayList<Player> players;
    private CopyOnWriteArrayList<Player> losers;
    private String image;
    private MatchType matchType;
    private int nPositions;
    private Player leader;

    private Cardboard(ArrayList<Player> players, MatchType matchType) {
        this.players = new CopyOnWriteArrayList<>();
        this.losers = new CopyOnWriteArrayList<>();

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

    public static Cardboard createInstance(ArrayList<Player> players, MatchType matchType){
        if(instance == null) instance = new Cardboard(players, matchType);
        return instance;
    }

    public static Cardboard getInstance(){
        return instance;
    }

    public CopyOnWriteArrayList<Player> getOrderedPlayers() {
        System.out.println("active players: " + players.size());
        players.sort(Comparator.comparingInt(
                p -> (this.leader.getPosition() - p.getPosition() + 24) % 24
        ));
        return players;
    }

    public CopyOnWriteArrayList<Player> getLosers() {
        return losers;
    }

    public String getImage() {
        return image;
    }

    public MatchType getMatchType() {
        return matchType;
    }

    public int getnPositions() {
        return nPositions;
    }

    public Player getLeader() {
        return leader;
    }

    /**
     * Method that permits to insert a player in the cardboard. Accepted parameters are StartingPoint. FIRST , SECOND, THIRD, FOURTH
     * If player is already inserted PlayerAlreadyInsertedInCardboardException will be thrown
     * If we're trying to insert a player in an already occupied position then InvalidStartingPoint will be thrown
     * @param target player to insert
     * @param startingPoint where to insert player
     */
    public void insertPlayer(Player target, StartingPoint startingPoint){
        if(target.getPosition() != null) throw new PlayerAlreadyInsertedInCardboardException();

        int integerStartingPoint = convertStartingPointToInteger(startingPoint);
        if(checkPosition(integerStartingPoint) == null){
            target.setPosition(integerStartingPoint);
        }
        else throw new InvalidStartingPoint();

        setLeader();
    }


    public void insertInRandomPoisition(Player p){
        if(checkPosition(convertStartingPointToInteger(StartingPoint.FIRST)) == null) insertPlayer(p, StartingPoint.FIRST);
        else if(checkPosition(convertStartingPointToInteger(StartingPoint.SECOND)) == null) insertPlayer(p, StartingPoint.SECOND);
        else if(checkPosition(convertStartingPointToInteger(StartingPoint.THIRD)) == null) insertPlayer(p, StartingPoint.THIRD);
        else if(checkPosition(convertStartingPointToInteger(StartingPoint.FOURTH)) == null) insertPlayer(p, StartingPoint.FOURTH);
    }

    /**
     * Method that gets invoked by insertPlayer. It updates the Leader before the actual game starts
     */
    private void setLeader(){
        int first = convertStartingPointToInteger(StartingPoint.FIRST);
        int second = convertStartingPointToInteger(StartingPoint.SECOND);
        int third = convertStartingPointToInteger(StartingPoint.THIRD);
        int fourth = convertStartingPointToInteger(StartingPoint.FOURTH);

        Player firstPlayer = checkPosition(first);
        Player secondPlayer = checkPosition(second);
        Player thirdPlayer = checkPosition(third);
        Player fourthPlayer = checkPosition(fourth);

        if(firstPlayer != null)  this.leader = firstPlayer;
        else if(secondPlayer != null)  this.leader = secondPlayer;
        else if(thirdPlayer != null) this.leader = thirdPlayer;
        else this.leader = fourthPlayer;
    }

    public void setLoser(Player p){
        players.remove(p);
        losers.add(p);

        if(leader == p && getOrderedPlayers().size() != 0){
            leader = getOrderedPlayers().getFirst();
        }
    }

    /**
     * Converts StartingPoint to int
     * @param startingPoint
     * @return
     */
    private int convertStartingPointToInteger(StartingPoint startingPoint){
        switch(startingPoint){
            case StartingPoint.FIRST:
                return 0;

            case StartingPoint.SECOND:
                if(this.matchType == MatchType.LEVEL_TWO) return 21;
                else return 16;

            case StartingPoint.THIRD:
                if(this.matchType == MatchType.LEVEL_TWO) return 19;
                else return 15;

            case StartingPoint.FOURTH:
                if(this.matchType == MatchType.LEVEL_TWO) return  18;
                else return 14;
        }
        return 0; //unreachable
    }

    /**
     * Modifies player positions in cardboard and handles overtakes
     * @param target player to move
     * @param steps steps to apply to the ship
     */
    public void incrementPosition(Player target, int steps){
        boolean leader = (target == this.leader);

        for(int i=1 ; i<=steps ; i++){
            int count = 0;
            int currentPosition = target.getPosition();
            while(checkPosition((currentPosition+1) % nPositions) != null){
                if(leader){
                    Player loser = checkPosition(currentPosition+1);
                    losers.add(loser);
                    players.remove(loser);
                }
                else if(checkPosition((currentPosition+1) % nPositions) == this.leader){
                    this.leader = target;
                }
                count++;
                currentPosition++;
            }
            target.incrementPosition(count+1, nPositions);
        }
    }

    /**
     * Modifies player positions and hamdles overtakes
     * @param target player to move
     * @param steps steps to apply to the ship
     */
    public void decrementPosition(Player target, int steps){
        boolean leader = (target == this.leader);
        boolean newLeaderChosen = false;

        for(int i=1 ; i<=steps ; i++){
            int count = 0;
            int currentPosition = target.getPosition();
            while(checkPosition((currentPosition-1) % nPositions) != null){
                if(leader && !newLeaderChosen){
                    Player newLeader = checkPosition(target.getPosition()-1);
                    this.leader = newLeader;
                    newLeaderChosen = true;
                }
                count++;
                currentPosition--;
            }
            target.decrementPosition(count+1, nPositions);
        }
    }

    /**
     * Returns the player in given position if it is present, null otherwise
     * @param position position to check
     * @return
     */
    private Player checkPosition(int position){
        for(Player p : players){
            if(p.getPosition() != null && p.getPosition() == position) return p;
        }

        return null;
    }

    public void printPlayerPositions(){
        for(Player p : players){
            System.out.println(p.getUsername()+": "+p.getPosition());
        }
    }

    public synchronized void checkAndSetLosers(){
        for(Player p : players){
            if(p.getBoard().countShipCrew() == 0) setLoser(p);
            if(p.getBoard().getCells()[7][7] == null) setLoser(p);
        }
    }
}
