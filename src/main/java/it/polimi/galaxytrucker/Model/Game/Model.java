package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidUsernameException;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Contains all the game data.
 */
public class Model {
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
            Player player = new Player(username, color);
            players.add(player);
        }

        this.cardboard = Cardboard.createInstance(this.players, matchType);
        this.cardDeck = CardDeck.createInstance(matchType);
        this.tileDeck = TileDeck.createInstance();

        for(Player p : players){
            p.setBoard(new Board(p.getColor(), matchType));
        }
    }

    /**
     * Creates instance of Model if it doesn't exist yet. If it exists this method returns the instance
     * @param matchType Learning or Level two
     * @return instance to be returner
     */
    public static Model instance(MatchType matchType, HashMap<String, Color> playerColors) {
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

    public void removePlayer(String username){
        Player p = findPlayer(username);
        cardboard.setLoser(p);
    }

    /**
     * sets player's board once is ready or when time runs out. This method will be invoked by the Server class
     *
     * @param player
     * @param board
     */
    public void setBoard(Player player, Board board) throws InvalidUsernameException {
        player.setBoard(board);
    }
}
