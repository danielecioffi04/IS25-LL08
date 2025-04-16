package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Cards.Card;
import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidUsernameException;
import it.polimi.galaxytrucker.Model.Game.Exceptions.ShipsNotReadyException;
import it.polimi.galaxytrucker.Model.Game.States.State;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Contains all the logic of the game. Manages game phases, contains player data, current card to be played and so on
 */
public class Model {
    private State currentState = null;
    private static Model instance;
    private ArrayList<Player> players;
    private CardDeck cardDeck;
    private TileDeck tileDeck;
    private MatchType matchType;

    private Model(MatchType matchType, HashMap<String, Color> playerColors) throws Exception {
        this.matchType = matchType;
        this.players = new ArrayList<>();

        for(int i=0 ; i<playerColors.size() ; i++){
            String username = (String) playerColors.keySet().toArray()[i];
            Color color = playerColors.get(username);
            players.add(new Player(username, color));
        }

        cardDeck = CardDeck.createInstance(matchType);
        tileDeck = TileDeck.createInstance();
    }

    /**
     * Creates instance of Model if it doesn't exist yet. If it exists this method returns the instance
     * @param matchType Learning or Level two
     * @return instance to be returner
     * @throws Exception exception thrown from the constuctor
     */
    public static Model instance(MatchType matchType, HashMap<String, Color> playerColors) throws Exception {
        if(instance == null) instance = new Model(matchType, playerColors);
        return instance;
    }

    public static Model instance(){
        return instance;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public CardDeck getCardDeck() {
        return cardDeck;
    }

    public TileDeck getTileDeck() {
        return tileDeck;
    }

    public MatchType getMatchType() {
        return matchType;
    }

    public State getCurrentState() {
        return currentState;
    }

    public void setCurrentState(State currentState) {
        this.currentState = currentState;
    }

    /**
     * sets starting point when ship is ready or when time runs out. This method will be invoked by the Server class
     * @param username
     * @param position
     */
    public synchronized void setStartingPoint(String username, int position) throws InvalidUsernameException {
        Player player = null;
        for(Player p : players){
            if(p.getUsername().equals(username)) player = p;
        }

        if(player == null) throw new InvalidUsernameException();
        player.setPosition(position);
    }

    /**
     * sets player's board once is ready or when time runs out. This method will be invoked by the Server class
     *
     * @param username
     * @param board
     */
    public void setBoard(String username, Board board) throws InvalidUsernameException {
        Player player = null;
        for(Player p : players){
            if(p.getUsername().equals(username)) player = p;
        }

        if(player == null) throw new InvalidUsernameException();
        player.setBoard(board);
    }

    /**
     * Methods that manages the phase in which players have to fix their errors
     * Checks every second if all the errors have been fixed
     * While this method is running the players will send server the changes to
     * apply to their ships. Once all errors are removed the game can move on
     */
    public void fixErrorsPhase() throws Exception {
        boolean ok = false;
        while(!ok){
            Thread.sleep(1000);
            ok = true;
            for(Player p : players){
                if(p.getBoard().checkErrors()) ok = false;
            }
        }
    }
}
