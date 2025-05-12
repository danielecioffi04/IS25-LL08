package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Model.Cards.Card;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Enums.StartingPoint;
import it.polimi.galaxytrucker.Model.Game.*;
import it.polimi.galaxytrucker.Model.Game.Board;
import it.polimi.galaxytrucker.Model.Game.CardDeck;
import it.polimi.galaxytrucker.Model.Game.Exceptions.CellNotAvailableException;
import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidStartingPoint;
import it.polimi.galaxytrucker.Model.Game.Exceptions.ReserveComponentsAlreadyFull;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.TileDeck;
import it.polimi.galaxytrucker.Model.Tiles.Tile;
import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages.DiscardedTilesUpdatedMessage;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.*;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.*;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;
import it.polimi.galaxytrucker.Network.Server.Server;
import it.polimi.galaxytrucker.Utils.DegreeConverter;
import it.polimi.galaxytrucker.Utils.FileNameExtractor;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Controller for managing the ship-building phase of the game. This class facilitates
 * interaction between the client and the underlying game model during the ship-building phase.
 * It provides methods for drawing tiles, placing components, reserving components, handling the hourglass
 * mechanics, and ending the ship-building process.
 */
public class ShipBuildingController extends Controller{
    private static ShipBuildingController instance;
    private Model model;
    private Hourglass hourglass;
    private int nShipsCompleted = 0;
    private boolean shipPhaseEnded = false;
    private Thread t = null; //Hourglass thread

    private ShipBuildingController(Server server) {
        super(server);
        model = Model.instance(ConnectionController.getInstance().getMatchType(), Server.getPlayerInfos());
        hourglass = Hourglass.getInstance(server);
    }

    public static ShipBuildingController getInstance(Server server) {
        if(instance == null) instance = new ShipBuildingController(server);
        return instance;
    }

    public static ShipBuildingController getInstance(){
        return instance;
    }

    public Model getModel() {
        return model;
    }

    public boolean isShipPhaseEnded() {
        return shipPhaseEnded;
    }

    public void setShipPhaseEnded(boolean shipPhaseEnded) {
        this.shipPhaseEnded = shipPhaseEnded;
    }

    public void startShipPhase() throws IOException {
        if(model.getMatchType() == MatchType.LEVEL_TWO){
            t = new Thread(hourglass);
            t.start();
        }
    }

    public Response drawTile(DrawTileRequest request){
        TileDeck tileDeck = model.getTileDeck();
        Tile tile = tileDeck.getRandomTile();

        DrawTileResponse response = new DrawTileResponse(request.getRequestID(), tile.getImage());

        return response;
    }

    public Response discardTile(DiscardTileRequest request){
        TileDeck tileDeck = model.getTileDeck();
        String tileName = FileNameExtractor.parseFileName(request.getImage());
        Tile tile = tileDeck.getTile("/Images/Tiles/"+tileName);
        tileDeck.discardTile(tile);

        DiscardTileResponse response = new DiscardTileResponse(request.getRequestID(), true);
        return response;
    }

    public Response viewPile(ViewCardsRequest request){
        CardDeck cardDeck = model.getCardDeck();
        Card[] pile = cardDeck.getPile(request.getPileNumber());

        if(pile == null) return new ViewCardsResponse(request.getRequestID(), false, null);
        else{
            ArrayList<String> images = new ArrayList<>();
            for(Card c : pile){
                images.add(c.getImage());
            }
            return new ViewCardsResponse(request.getRequestID(), true, images);
        }
    }

    public Response placeTile(ClientHandler clientHandler, PlaceTileRequest request){
        TileDeck tileDeck = model.getTileDeck();
        String tileName = FileNameExtractor.parseFileName(request.getImage());
        Tile tile = tileDeck.getTile("/Images/Tiles/"+tileName);
        Board board = model.getBoard(clientHandler.getUsername());
        try {
            int row = request.getRow() + 5;
            int col = request.getCol() + 4;
            int rotation = DegreeConverter.convert(request.getRotation());
            System.out.println(tile.getImage()+" "+row + " " + col + " " + rotation);
            board.addComponent(tile, row, col, rotation);
            tile.setPickable(false);
        } catch (CellNotAvailableException e) {
            return new PlaceTileResponse(request.getRequestID(), false);
        }

        if(tile == board.getReservingComponent1()){board.setReservingComponent1(null);}
        if(tile == board.getReservingComponent2()){board.setReservingComponent2(null);}
        return new PlaceTileResponse(request.getRequestID(), true);
    }

    public Response reserveComponent(ClientHandler clientHandler, ReserveComponentRequest request){
        TileDeck tileDeck = model.getTileDeck();
        String tileName = FileNameExtractor.parseFileName(request.getImage());
        Tile tile = tileDeck.getTile("/Images/Tiles/"+tileName);
        Board board = model.getBoard(clientHandler.getUsername());

        try{
            board.reserveComponent(tile);
        }catch(ReserveComponentsAlreadyFull e){
            return new ReserveComponentResponse(request.getRequestID(), false);
        }

        return new ReserveComponentResponse(request.getRequestID(), true);
    }

    public Response flipHourglass(ClientHandler clientHandler, FlipHourglassRequest request){
        boolean result = hourglass.flip();
        if(result) return new FlipHourglassResponse(request.getRequestID(), true);
        else return new FlipHourglassResponse(request.getRequestID(), false); //Hourglass already flipped
    }

    public Response getVisibleTiles(ClientHandler clientHandler, GetVisibleTilesRequest request){
        TileDeck tileDeck = model.getTileDeck();
        ArrayList<Tile> tiles = tileDeck.getPickableTiles();
        ArrayList<String> images = new ArrayList<>();

        for(Tile t : tiles){
            images.add(t.getImage());
        }

        return new GetVisibleCardsResponse(request.getRequestID(), images);
    }

    public Response getCentralCabin(ClientHandler clientHandler, GetCentralTileRequest request){
        Board board = model.getBoard(clientHandler.getUsername());
        Tile centralCabin = board.getCells()[7][7];

        return new GetCentralTileResponse(request.getRequestID(), centralCabin.getImage());
    }

    public Response endShip(ClientHandler clientHandler, EndShipRequest request){
        Cardboard cardboard = model.getCardboard();
        Player target = model.findPlayer(clientHandler.getUsername());
        StartingPoint startingPoint = parseStartingPoint(request.getPosition());

        try {
            cardboard.insertPlayer(target, startingPoint);
        } catch (InvalidStartingPoint e) {
            return new EndShipResponse(request.getRequestID(), false);
        }

        nShipsCompleted++;
        if(nShipsCompleted == ConnectionController.getInstance().getMaxPlayers()){
            if(ConnectionController.getInstance().getMatchType() == MatchType.LEVEL_TWO) hourglass.setEnded(true);
            System.out.println("ShipBuildingPhase ended");
            shipPhaseEnded = true;
        }

        return new EndShipResponse(request.getRequestID(), true);
    }

    public Response viewDiscardedTiles(ViewDiscardedTilesRequest request){
        TileDeck tileDeck = model.getTileDeck();
        ArrayList<Tile> tiles = tileDeck.getPickableTiles();
        ArrayList<String> images = new ArrayList<>();

        for(Tile t : tiles){
            images.add(t.getImage());
        }

        return new ViewDiscardedTilesResponse(request.getRequestID(), images);
    }

    public Response chooseDiscardedTile(ChooseDiscardedTileRequest request) throws IOException {
        TileDeck tileDeck = model.getTileDeck();
        String tileName = FileNameExtractor.parseFileName(request.getImage());
        Tile tile = tileDeck.getTile("/Images/Tiles/"+tileName);
        tileDeck.setNotPickable(tile);

        ArrayList<Tile> tiles = tileDeck.getPickableTiles();
        ArrayList<String> images = new ArrayList<>();

        for(Tile t : tiles){
            images.add(t.getImage());
        }

        broadcastMessageLater(new DiscardedTilesUpdatedMessage(images));
        return new ChooseDiscardedTileResponse(request.getRequestID(), true);
    }

    public void broadcastMessageLater(Message message){
        Thread t = new Thread(()->{
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            try {
                getServer().broadcastMessage(message);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        t.start();
    }

    public Response getMatchType(GetMatchTypeRequest request){
        return new GetMatchTypeResponse(request.getRequestID(), model.getMatchType());
    }


    private StartingPoint parseStartingPoint(int position){
        switch (position){
            case 1: return StartingPoint.FIRST;
            case 2: return StartingPoint.SECOND;
            case 3: return StartingPoint.THIRD;
            case 4: return StartingPoint.FOURTH;
            default: return null;
        }
    }


}