package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Cards.Card;

import java.util.ArrayList;

/**
 * Contains all the logic of the game. Manages game phases, contains player data, current card to be played and so on
 */
public class Model {
    private static Model instance;
    private ArrayList<Player> players;
    private CardDeck cardDeck;
    private TileDeck tileDeck;
    private Card currentCard;
    private MatchType matchType;
    private Hourglass hourglass;
    private Player leader = null;

    private Model(MatchType matchType, ArrayList<Color> colors, ArrayList<String> usernames) throws Exception {
        this.matchType = matchType;
        this.players = new ArrayList<>();
        hourglass = Hourglass.getInstance();

        if(colors.size() != usernames.size()) throw new Exception("Invalid parameters in Model Constructor, colors and usernames have different sizes");

        for(int i=0 ; i<colors.size() ; i++){
            players.add(new Player(usernames.get(i), colors.get(i)));
        }

        cardDeck = new CardDeck(matchType);
        tileDeck = new TileDeck();
        currentCard = null;
    }

    /**
     * Creates instance of Model if it doesn't exist yet. If it exists this method returns the instance
     * @param matchType Learning or Level two
     * @param colors Colors of the players
     * @param usernames players usernames
     * @return instance to be returner
     * @throws Exception exception thrown from the constuctor
     */
    public static Model instance(MatchType matchType, ArrayList<Color> colors, ArrayList<String> usernames) throws Exception {
        if(instance == null) instance = new Model(matchType, colors, usernames);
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

    public Card getCurrentCard() {
        return currentCard;
    }

    private void setCurrentCard(Card c){
        this.currentCard = c;
    }

    public MatchType getMatchType() {
        return matchType;
    }

    public Hourglass getHourglass() {
        return hourglass;
    }

    /**
     * sets starting point when ship is ready or when time runs out. This method will be invoked by the Server class
     * @param username
     * @param position
     */
    public synchronized void setStartingPoint(String username, int position) throws Exception {
        Player player = null;
        for(Player p : players){
            if(p.getUsername().equals(username)) player = p;
        }

        if(player == null) throw new Exception("Invalid username");
        player.setPosition(position);
    }

    /**
     * sets player's board once is ready or when time runs out. This method will be invoked by the Server class
     *
     * @param username
     * @param board
     */
    public void setBoard(String username, Board board) throws Exception {
        Player player = null;
        for(Player p : players){
            if(p.getUsername().equals(username)) player = p;
        }

        if(player == null) throw new Exception("Invalid username");
        player.setBoard(board);
    }

    /**
     * function that returns true only if all the boards and starting positions are set
     * @return boolean value representing if the infos needed are ready or not
     */
    public boolean checkPlayerBoards() throws InterruptedException {
        for(Player p : players){
            if(p.getBoard() == null || p.getPosition() == -404) return false;
        }
        return true;
    }

    /**
     *Ship Building phase.
     *When this method ends the server must send all the ships infos by invoking the setStartingPoint and setBoard methods
     *if they have not been sent within the hourglass time.
     */
    public boolean buildShips() throws InterruptedException {
        Thread thread = new Thread(hourglass);
        thread.start();

        while(!checkPlayerBoards() && thread.isAlive()){} //Waits for hourglass to finish or ends when all boards are ready before time runs out
        System.out.println("ship phase ended!");
        return checkPlayerBoards();
    }

    /**
     * Mid Game Phase
     */
    public void midGamePhase() throws Exception {
        if(!checkPlayerBoards()) throw new Exception("Players are not ready to continue game");
    }
}
