package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Enums.Color;
import it.polimi.galaxytrucker.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Cards.Card;

import java.util.ArrayList;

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
        buildShips();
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

    private void buildShips() {
        Thread thread = new Thread(hourglass);
        thread.start();

        
    }
}
