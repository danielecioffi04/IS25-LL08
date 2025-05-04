package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Model.Cards.Card;
import it.polimi.galaxytrucker.Model.Game.*;
import it.polimi.galaxytrucker.Model.Game.Exceptions.CellNotAvailableException;
import it.polimi.galaxytrucker.Model.Game.Exceptions.ReserveComponentsAlreadyFull;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.TileDeck;
import it.polimi.galaxytrucker.Model.Tiles.Tile;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.*;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.*;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;
import java.util.ArrayList;

public class ShipBuildingController extends Controller{
    private static ShipBuildingController instance;
    private Model model;
    private Hourglass hourglass;
    private boolean shipPhaseEnded = false;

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

    public void startShipPhase() throws IOException {
        Thread t = new Thread(hourglass);
        t.start();
    }

    public Response drawTile(DrawTileRequest request){
        TileDeck tileDeck = model.getTileDeck();
        Tile tile = tileDeck.getRandomTile();

        DrawTileResponse response = new DrawTileResponse(request.getRequestID(), tile.getImage());
        return response;
    }

    public Response discardTile(DiscardTileRequest request){
        TileDeck tileDeck = model.getTileDeck();
        Tile tile = tileDeck.getTile(request.getImage());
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
        Tile t = tileDeck.getTile(request.getImage());
        Board board = model.getBoard(clientHandler.getUsername());
        try {
            board.addComponent(t, request.getRow(), request.getCol(), request.getRotation());
        } catch (CellNotAvailableException e) {
            return new PlaceTileResponse(request.getRequestID(), false);
        }

        return new PlaceTileResponse(request.getRequestID(), true);
    }

    public Response reserveComponent(ClientHandler clientHandler, ReserveComponentRequest request){
        TileDeck tileDeck = model.getTileDeck();
        Tile t = tileDeck.getTile(request.getImage());
        Board board = model.getBoard(clientHandler.getUsername());

        try{
            board.reserveComponent(t);
        }catch(ReserveComponentsAlreadyFull e){
            return new ReserveComponentResponse(request.getRequestID(), false);
        }

        return new ReserveComponentResponse(request.getRequestID(), true);
    }

    public Response endShip(EndShipRequest request){
        return new EndShipResponse(request.getRequestID(), true);
    }


}
