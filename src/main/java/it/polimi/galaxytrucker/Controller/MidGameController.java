package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Controller.CardControllers.*;
import it.polimi.galaxytrucker.Model.Cards.*;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Game.*;
import it.polimi.galaxytrucker.Model.Tiles.*;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.LeaderUpdatedMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.NewCardDrawnMessage;
import it.polimi.galaxytrucker.Network.Messages.MidGameMessages.UpdatePositionsMessage;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests.*;
import it.polimi.galaxytrucker.Network.Requests.Utils.TileWrapper;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses.*;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;
import it.polimi.galaxytrucker.Network.Server.Server;
import it.polimi.galaxytrucker.Utils.FileNameExtractor;
import javafx.util.Pair;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Controls the mid-game phase of the game, handling operations such as retrieving the board state,
 * drawing cards, and fetching firepower or engine power of other players.
 * This class follows a singleton design pattern to ensure only one instance exists during the execution.
 * Extends the abstract {@code Controller} class for server-related functionalities.
 */
public class MidGameController extends Controller {
    private static MidGameController instance;
    private Model model;
    private boolean midGameEnded = false;
    private final CardControllerRegistry cardControllerRegistry;

    private MidGameController(Server server) {
        super(server);
        model = Model.instance(ConnectionController.getInstance().getMatchType(), Server.getPlayerInfos());
        cardControllerRegistry = CardControllerRegistry.getInstance(server);
    }

    public static MidGameController getInstance(Server server) {
        if(instance == null) instance = new MidGameController(server);
        return instance;
    }

    public CardControllerRegistry getCardControllerRegistry() {
        return cardControllerRegistry;
    }

    public static MidGameController getInstance() {
        return instance;
    }

    public Model getModel() {
        return model;
    }

    public boolean isMidGameEnded() {
        return midGameEnded;
    }

    public void setMidGameEnded(boolean midGameEnded) {
        this.midGameEnded = midGameEnded;
    }

    public Response getBoard(ClientHandler clientHandler, GetBoardRequest request){
        Board board = model.getBoard(clientHandler.getUsername());
        TileWrapper[][] tiles = createTilesMatrix(board);

        return new GetBoardResponse(request.getRequestID(), tiles);
    }

    private static TileWrapper[][] createTilesMatrix(Board board) {
        TileWrapper[][] tiles = new TileWrapper[13][13];

        for(int i = 0; i < 13; i++){
            for(int j = 0; j < 13; j++){
                if(board.getCells()[i][j] != null){
                    tiles[i][j] = new TileWrapper(board.getCells()[i][j].getImage(), board.getCells()[i][j].getRotation());
                }
            }
        }
        return tiles;
    }

    public Response getAllPlayerBoards(ClientHandler clientHandler, GetAllBoardsRequest request){
        ArrayList<TileWrapper[][]> boards = new ArrayList<>();

        for(Player p : model.getPlayers()){
            if(!p.getUsername().equals(clientHandler.getUsername())) boards.add(createTilesMatrix(p.getBoard()));
        }

        return new GetAllBoardsResponse(request.getRequestID(), boards, model.getMatchType());
    }

    public Response drawCard(ClientHandler clientHandler, DrawCardRequest request){
        CardDeck cardDeck = model.getCardDeck();
        Card card = cardDeck.drawCard();
        String image = null;
        CardType type = null;

        if(card != null){
            image = card.getImage();
            type = card.getType();
        }
        else{
            midGameEnded = true;
        }

        broadcastMessageLater(new NewCardDrawnMessage(image));

        return new DrawCardResponse(request.getRequestID(), image, type);
    }

    public Response seeOtherFirepowers(ClientHandler clientHandler, SeeOtherFirepowersRequest request){
        ArrayList<Player> players = model.getPlayers();
        ArrayList<Pair<String, Double>> firePowers = new ArrayList<>();
        int i = 0;

        for(Player player : players){
            if(player == model.findPlayer(clientHandler.getUsername())){continue;}
            firePowers.add(new Pair<>(player.getUsername(), player.getBoard().countEffectiveFirePower()));
            i++;
        }

        return new SeeOtherFirepowersResponse(request.getRequestID(), firePowers);
    }

    public Response getPositions(GetPositionsRequest request){
        HashMap<Color, Integer> positions = new HashMap<>();
        ArrayList<Color> losers = new ArrayList<>();
        CopyOnWriteArrayList<Player> players = model.getCardboard().getOrderedPlayers();

        for(Player p : players){
            positions.put(p.getColor(), p.getPosition());
        }
        for(Player p : model.getCardboard().getLosers()){
            losers.add(p.getColor());
        }

        return new GetPositionsResponse(request.getRequestID(), positions, losers);
    }

    public Response seeOtherEnginePowers(ClientHandler clientHandler, SeeOtherEnginepowersRequest request){
        ArrayList<Player> players = model.getPlayers();
        ArrayList<Pair<String, Integer>> enginePowers = new ArrayList<>();
        int i = 0;

        for(Player player : players){
            if(player == model.findPlayer(clientHandler.getUsername())){continue;}
            enginePowers.add(new Pair<>(player.getUsername(), player.getBoard().countEffectiveEnginePower()));
            i++;
        }

        return new SeeOtherEnginePowersResponse(request.getRequestID(), enginePowers);
    }

    public Response getTileInfos(ClientHandler clientHandler, GetTileInfosRequest request){
        Tile t = model.getBoard(clientHandler.getUsername()).getCells()[request.getRow()][request.getCol()];
        String title = null;
        String body = null;

        if(t instanceof CentralCabin){
            title = "Central Cabin";
            body = "Astronauts: "+((CentralCabin) t).getN_humans();
        }
        if(t instanceof Cabin){
            title = "Cabin";
            body = "Astronauts: "+((Cabin) t).getN_humans()+"\nYellowAlien: "+((Cabin) t).isYellowAlien()+"\nPurpleAlien: "+((Cabin) t).isPurpleAlien();
        }
        if(t instanceof BatteryComponent){
            title = "Battery Component";
            body = "Batteries: "+((BatteryComponent) t).getN_batteries();
        }
        if(t instanceof CargoHold){
            title = "Cargo Hold";
            body = "Green boxes: "+((CargoHold) t).getGoods().get(Color.GREEN) + "\nYellow boxes: "+((CargoHold) t).getGoods().get(Color.YELLOW)+"\nBlue boxes: "+((CargoHold) t).getGoods().get(Color.BLUE);
        }
        if(t instanceof SpecialCargoHold){
            title = "Special Cargo Hold";
            body = "Red boxes: " + ((SpecialCargoHold) t).getGoods().get(Color.RED) + "\nGreen boxes: "+((SpecialCargoHold) t).getGoods().get(Color.GREEN);
        }

        return new GetTileInfosResponse(request.getRequestID(), title, body);
    }

    public Response isLeader(ClientHandler clientHandler, LeaderRequest request){
        Cardboard cardboard = model.getCardboard();

        if(cardboard.getLeader().getUsername().equals(clientHandler.getUsername())){
            return new LeaderResponse(request.getRequestID(), true);
        }
        return new LeaderResponse(request.getRequestID(), false);
    }

    public Response applyEffect(ClientHandler clientHandler, ApplyEffectRequest request){
        CardDeck cardDeck = model.getCardDeck();
        String cardName = FileNameExtractor.parseFileName(request.getImage());
        Card card = cardDeck.getCardFromImage(cardName);
        CardType type = card.getType();

        Thread t;

        switch(type){
            case CardType.STARDUST: //DONE
                cardControllerRegistry.setCurrentCardController(new StardustController(getServer(), (Stardust) card));
                break;

            case CardType.EPIDEMIC: //DONE
                cardControllerRegistry.setCurrentCardController(new EpidemicController(getServer(), (Epidemic) card));
                break;

            case CardType.ABANDONED_SHIP: //DONE
                cardControllerRegistry.setCurrentCardController(new AbandonedShipController(getServer(), (AbandonedShip) card));
                break;

            case CardType.ABANDONED_STATION: //DONE
                cardControllerRegistry.setCurrentCardController(new AbandonedStationController(getServer(), (AbandonedStation) card));
                break;

            case CardType.COMBAT_ZONE: //DONE
                cardControllerRegistry.setCurrentCardController(new CombatZoneController(getServer(), (CombatZone) card));
                break;

            case CardType.METEOR_SWARM: //DONE
                cardControllerRegistry.setCurrentCardController(new MeteorSwarmController(getServer(), (MeteorSwarm) card));
                break;

            case CardType.OPEN_SPACE: //DONE
                cardControllerRegistry.setCurrentCardController(new OpenSpaceController(getServer(), (OpenSpace) card));
                break;

            case CardType.PIRATES://DONE
                cardControllerRegistry.setCurrentCardController(new PiratesController(getServer(), (Pirates)card));
                break;

            case CardType.PLANET: //DONE
                cardControllerRegistry.setCurrentCardController(new PlanetsController(getServer(), (Planets) card));
                break;

            case CardType.SLAVERS: //DONE
                cardControllerRegistry.setCurrentCardController(new SlaversController(getServer(), (Slavers)card));
                break;

            case CardType.SMUGGLERS: //DONE
                cardControllerRegistry.setCurrentCardController(new SmugglersController(getServer(), (Smugglers) card));
                break;
        }
        t = new Thread(cardControllerRegistry.getCurrentCardController());
        t.start();

        return new ApplyEffectResponse(request.getRequestID(), true);
    }

    public Response isEffectEnded(IsEffectEndedRequest request){
        boolean result = cardControllerRegistry.getCurrentCardController() != null && cardControllerRegistry.getCurrentCardController().isEffectEnded();
        return new IsEffectEndedResponse(request.getRequestID(), result);
    }

    public Response isAsteroidPhaseEnded(IsAsteroidPhaseEndedRequest request){
        CardController currentCardController = cardControllerRegistry.getCurrentCardController();
        boolean result;
        if(currentCardController instanceof PiratesController) result = ((PiratesController) currentCardController).isAsteroidPhaseEnded();
        else if(currentCardController instanceof CombatZoneController) result = ((CombatZoneController) currentCardController).isAsteroidPhaseEnded();
        else if(currentCardController instanceof MeteorSwarmController) result = ((MeteorSwarmController) currentCardController).isAsteroidPhaseEnded();
        else result = false;

        return new IsAsteroidPhaseEndedResponse(request.getRequestID(), result);
    }

    public Response useShield(ClientHandler clientHandler, UseShieldRequest request) {
        Player target = model.findPlayer(clientHandler.getUsername());
        int choice;
        if(request.isUse()) choice = 1;
        else choice = -1;

        cardControllerRegistry.getCurrentCardController().setShieldChoice(target, choice);

        return new UseShieldResponse(request.getRequestID(), true);
    }

    public Response useDoubleCannon(ClientHandler clientHandler, UseDoubleCannonRequest request){
        Player target = model.findPlayer(clientHandler.getUsername());
        int choice;
        if(request.isUse()) choice = 1;
        else choice = -1;

        cardControllerRegistry.getCurrentCardController().setCannonChoice(target, choice);

        return new UseDoubleCannonResponse(request.getRequestID(), true);
    }

    public Response shootAsteroid(ShootAsteroidRequest request) {
        Thread t;

        if(cardControllerRegistry.getCurrentCardController() instanceof PiratesController){
            t = new Thread(()->{
                try {
                    ((PiratesController) cardControllerRegistry.getCurrentCardController()).shootAsteroids();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
            t.start();
            return new ShootAsteroidResponse(request.getRequestID(), true);
        }
        else if(cardControllerRegistry.getCurrentCardController() instanceof MeteorSwarmController){
            t = new Thread(()->{
                try {
                    ((MeteorSwarmController) cardControllerRegistry.getCurrentCardController()).shootAsteroids();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
            t.start();
            return new ShootAsteroidResponse(request.getRequestID(), true);
        }
        else if(cardControllerRegistry.getCurrentCardController() instanceof CombatZoneController){
            t = new Thread(()->{
                try {
                    ((CombatZoneController) cardControllerRegistry.getCurrentCardController()).shootAsteroids();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
            t.start();
            return new ShootAsteroidResponse(request.getRequestID(), true);
        }
        return new ShootAsteroidResponse(request.requestID, false);
    }

    public void updatePositions() throws IOException {
        HashMap<Color, Integer> positions = new HashMap<>();

        for(Player player : model.getCardboard().getOrderedPlayers()){
            positions.put(player.getColor(), player.getPosition());
        }
        getServer().broadcastMessage(new UpdatePositionsMessage(positions));
        getServer().broadcastMessage(new LeaderUpdatedMessage());
    }

    public Response activateCannon(ClientHandler clientHandler, ActivateDoubleCannonRequest request) {
        Board board = model.getBoard(clientHandler.getUsername());

        try{
            board.activateCannon(request.getRow(), request.getCol());
        }
        catch(Exception e){
            e.printStackTrace();
            return new ActivateDoubleCannonResponse(request.getRequestID(), false, e.getMessage());
        }

        return new ActivateDoubleCannonResponse(request.getRequestID(), true, "Activated");
    }

    public Response activateEngine(ClientHandler clientHandler, ActivateDoubleEngineRequest request) {
        Board board = model.getBoard(clientHandler.getUsername());

        try{
            board.activateEngine(request.getRow(), request.getCol());
        }
        catch(Exception e){
            System.err.println(e);
            return new ActivateDoubleEngineResponse(request.getRequestID(), false, e.getMessage());
        }

        return new ActivateDoubleEngineResponse(request.getRequestID(), true, "Activated");
    }

    public Response endSelectionPhase(ClientHandler clientHandler, EndSelectionPhaseRequest request) {
        Player target = model.findPlayer(clientHandler.getUsername());

        cardControllerRegistry.getCurrentCardController().endSelection(target);

        return new EndSelectionPhaseResponse(request.getRequestID(), true);
    }

    public Response acceptReward(ClientHandler clientHandler, AcceptRewardRequest request) {
        if(request.isAccepted()) {
            cardControllerRegistry.getCurrentCardController().setRewardAccepted(1);
        }
        else{
            cardControllerRegistry.getCurrentCardController().setRewardAccepted(-1);
        }
        return new AcceptRewardResponse(request.getRequestID(), true);
    }

    public Response choosePlanet(ClientHandler clientHandler, ChoosePlanetRequest request) {
        Player target = model.findPlayer(clientHandler.getUsername());

        cardControllerRegistry.getCurrentCardController().setPlanetChoice(target, request.getChoice());

        return new ChoosePlanetResponse(request.getRequestID(), true);
    }

    public Response getCurrentCard(GetCurrentCardRequest request) {
        CardDeck cardDeck = model.getCardDeck();
        Card card = cardDeck.getCurrentCard();

        if(card != null) return new GetCurrentCardResponse(request.getRequestID(), card.getImage());
        else return new GetCurrentCardResponse(request.getRequestID(), null);
    }
}
