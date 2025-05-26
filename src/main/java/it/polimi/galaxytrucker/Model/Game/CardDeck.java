package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Cards.AbandonedShip;
import it.polimi.galaxytrucker.Model.Cards.CombatZone;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Cards.Card;
import it.polimi.galaxytrucker.Model.Game.Exceptions.CardDeckAlreadyCreatedException;
import it.polimi.galaxytrucker.Model.Utils.CardParsers.*;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.InvalidJSONCardLvlException;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.InvalidJSONDirectionException;
import it.polimi.galaxytrucker.Model.Utils.Exceptions.JSONParsingException;
import org.json.JSONException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/**
 * Class that contains all the data structures to create card deck used in the game
 */
public class CardDeck {
    private static CardDeck instance = null;
    private final MatchType matchType;
    private ArrayList<Card> allCards;
    private ArrayList<Card> travelDeck;
    private ArrayList<Card> levelOneCards;
    private ArrayList<Card> levelTwoCards;
    private ArrayList<Card> learningCards;
    private Card piles[][];
    private static Random randomGenerator = new Random();
    private Card currentCard = null;

    /**
     * Initializes all the arrays and creates decks
     * @param matchType i.e. Learning or level two
     * @throws JSONParsingException exception thrown if there are errors with JSONParsers
     */
    private CardDeck(MatchType matchType) throws JSONParsingException {
        this.matchType = matchType;
        allCards = new ArrayList<>();
        travelDeck = new ArrayList<>();
        levelOneCards = new ArrayList<>();
        levelTwoCards = new ArrayList<>();
        learningCards = new ArrayList<>();

        allCards.addAll(CombatZonesJSONParser.parse());
        allCards.addAll(PiratesJSONParser.parse());
        allCards.addAll(MeteorSwarmJSONParser.parse());
<<<<<<< HEAD
        allCards.addAll(NoAttributesCard.getCards());
=======
        allCards.addAll(PiratesJSONParser.parse());
        allCards.addAll(NoAttributesCard.getCards());
        allCards.addAll(CombatZonesJSONParser.parse());
>>>>>>> ec934b99a1970179694b9b3df0c40a5fbb39a9e8
        allCards.addAll(SmugglersJSONParser.parse());
        allCards.addAll(AbandonedStationsJSONParser.parse());
        allCards.addAll(SlaversJSONParser.parse());
        allCards.addAll(AbandonedShipsJSONParser.parse());
        allCards.addAll(PlanetsJSONParser.parse());
        setDecks();
        createDeck();
        shuffle();
    }

    public static CardDeck createInstance(MatchType matchType) {
        if(instance == null) instance = new CardDeck(matchType);
        return instance;
    }

    public static CardDeck getInstance(){
        return instance;
    }

    /**
     * Divides all the cards in allCards and creates two decks, one for level one cards and another for level two cards
     */
    private void setDecks(){
        for(Card card : allCards){
            if(card.getLevel() == CardLevel.one) levelOneCards.add(card);
            else levelTwoCards.add(card);

            if(card.isLearning()) learningCards.add(card);
        }
    }

    public Card getCurrentCard() {
        return currentCard;
    }

    /**
     * Creates piles and travelDeck by calling buildPiles() and createLevelTwoTravelDeck() (if matchType = 2)
     */
    public void createDeck(){
        if(matchType == MatchType.LEVEL_TWO){
            buildPiles();
            createLevelTwoTravelDeck();
        }
        else travelDeck = learningCards;
    }

    /**
     * Creates the consultable piles for level two matches
     */
    private void buildPiles(){
        piles = new Card[3][3];
        for(int i=0 ; i<3 ; i++){
            Card pickedCard;

            pickedCard = levelOneCards.get(randomGenerator.nextInt(levelOneCards.size()));
            pickedCard.setConsultable(true);
            piles[i][0] = pickedCard;
            allCards.remove(pickedCard);

            pickedCard = levelTwoCards.get(randomGenerator.nextInt(levelTwoCards.size()));
            pickedCard.setConsultable(true);
            piles[i][1] = pickedCard;
            allCards.remove(pickedCard);

            pickedCard = levelTwoCards.get(randomGenerator.nextInt(levelTwoCards.size()));
            pickedCard.setConsultable(true);
            piles[i][2] = pickedCard;
            allCards.remove(pickedCard);
        }
    }

    /**
     * Retrieves a pile of cards at the specified index if it is marked as visible.
     * Sets the visibility of the pile to false after retrieval.
     *
     * @param x the index of the pile to retrieve
     * @return the array of cards at the given index if the pile is visible, otherwise null
     */
    public Card[] getPile(int x){
        return piles[x];
    }

    /**
     * Creates the travel deck for games with matchType = 2
     */
    private void createLevelTwoTravelDeck(){
        Card pickedCard;

        pickedCard = levelOneCards.get(randomGenerator.nextInt(levelOneCards.size()));
        pickedCard.setConsultable(true);
        travelDeck.add(pickedCard);
        allCards.remove(pickedCard);

        pickedCard = levelTwoCards.get(randomGenerator.nextInt(levelTwoCards.size()));
        pickedCard.setConsultable(true);
        travelDeck.add(pickedCard);
        allCards.remove(pickedCard);

        pickedCard = levelTwoCards.get(randomGenerator.nextInt(levelTwoCards.size()));
        pickedCard.setConsultable(true);
        travelDeck.add(pickedCard);
        allCards.remove(pickedCard);

        for(Card[] array : piles){
            for(Card c : array){
                travelDeck.add(c);
            }
        }
    }

    /**
     * Draws a random card from the travelDeck and then removes it
     * @return
     */
    public Card drawCard(){
        if(travelDeck.size() == 0) return null;
        int randomIndex = randomGenerator.nextInt(travelDeck.size());
        Card result = travelDeck.get(randomIndex);

        travelDeck.remove(result);
        allCards.add(result);

        currentCard = result;

        System.out.println("Remaining cards: "+travelDeck.size());

        return result;
    }

    /**
     * Shuffles the decks
     */
    public void shuffle(){
        Collections.shuffle(travelDeck);
    }

    public MatchType getMatchType() {
        return matchType;
    }

    public ArrayList<Card> getTravelDeck() {
        return travelDeck;
    }

    public Card[][] getPiles() {
        return piles;
    }

    public Card getCardFromImage(String image){
        for(Card card : allCards){
            if(card.getImage().equals(image)) return card;
        }
        for(Card card : travelDeck){
            if(card.getImage().equals(image)) return card;
        }
        for(Card card : learningCards){
            if(card.getImage().equals(image)) return card;
        }

        return null;
    }

}