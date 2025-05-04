package it.polimi.galaxytrucker.Controller;

import it.polimi.galaxytrucker.Model.Cards.Card;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Game.Board;
import it.polimi.galaxytrucker.Model.Game.CardDeck;
import it.polimi.galaxytrucker.Model.Game.Exceptions.CellNotAvailableException;
import it.polimi.galaxytrucker.Model.Game.Model;
import it.polimi.galaxytrucker.Model.Game.TileDeck;
import it.polimi.galaxytrucker.Model.Tiles.Tile;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.DiscardTileRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.DrawTileRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.PlaceTileRequest;
import it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests.ViewCardsRequest;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.DiscardTileResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.DrawTileResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.PlaceTileResponse;
import it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses.ViewCardsResponse;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;
import it.polimi.galaxytrucker.Network.Server.Server;
import it.polimi.galaxytrucker.Utils.FileNameExtractor;

import java.util.ArrayList;

public class ShipBuildingController extends Controller{
    private static ShipBuildingController instance;
    private Model model;
    private boolean shipPhaseEnded = false;

    private ShipBuildingController(Server server) {
        super(server);
        model = Model.instance(MatchType.LEVEL_TWO, Server.getPlayerInfos());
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

    public Response PlaceTileRequest(ClientHandler clientHandler, PlaceTileRequest request){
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
}
