package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Cards.Card;
import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidUsernameException;
import it.polimi.galaxytrucker.Model.Game.Exceptions.ShipsNotReadyException;
import it.polimi.galaxytrucker.Model.Game.States.ShipBuildingState;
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
    private Cardboard cardboard;

    private Model(MatchType matchType, HashMap<String, Color> playerColors) {
        this.matchType = matchType;
        this.players = new ArrayList<>();

        for(int i=0 ; i<playerColors.size() ; i++){
            String username = (String) playerColors.keySet().toArray()[i];
            Color color = playerColors.get(username);
            players.add(new Player(username, color));
        }

        this.cardboard = Cardboard.createInstance(this.players, matchType);
        this.cardDeck = CardDeck.createInstance(matchType);
        this.tileDeck = TileDeck.createInstance();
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

    public void startGame(){
        currentState = new ShipBuildingState();
        currentState.activity();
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

    public Cardboard getCardboard() {
        return cardboard;
    }

    public Player findPlayer(String username){
        for(Player p : players){
            if(p.getUsername().equals(username)){
                return p;
            }
        }
        throw new InvalidUsernameException();
    }

    /**
     * Returns board of the player having the given username
     * @param username username to search
     * @return board to be returned
     */
    public Board getBoard(String username){
        for(Player p : players){
            if(p.getUsername().equals(username)) return p.getBoard();
        }
        return null;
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
}
