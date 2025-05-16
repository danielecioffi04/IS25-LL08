package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Model.Tiles.Cabin;
import it.polimi.galaxytrucker.Model.Tiles.CentralCabin;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.NoHumanToRemoveException;
import it.polimi.galaxytrucker.Model.Tiles.Tile;

import java.util.ArrayList;

public class Epidemic extends Card{
    public Epidemic(CardLevel lvl, Boolean learning, CardType type, String image) {
        super(learning, type, image, lvl);
    }

    @Override
    public void effect(EffectContext ctx) {
        for(Player target : ctx.getCardboard().getOrderedPlayers()){
            ArrayList<Tile> occupiedCabins = new ArrayList<>();

            for(int row = 5; row < 10; row++){
                for(int col = 4; col < 11; col++){
                    Tile tile = target.getBoard().getCells()[row][col];

                    if(tile == null) { continue; }

                    boolean ok = false;

                    if(tile instanceof Cabin && (((Cabin) tile).getN_humans() > 0
                            || ((Cabin) tile).isPurpleAlien() || ((Cabin) tile).isYellowAlien())){
                        ok = checkDirections(tile, occupiedCabins);
                    }

                    if(!ok && tile instanceof CentralCabin && !(tile instanceof Cabin) && ((CentralCabin)tile).getN_humans() > 0){
                        checkDirections(tile, occupiedCabins);
                    }
                }
            }

            removeCrew(occupiedCabins);
        }
    }

    private boolean checkDirections(Tile tile, ArrayList<Tile> occupiedCabins){
        boolean ok;

        Tile leftTile = tile.getLeft_side().getTile();
        ok = checkNearTile(tile, leftTile, occupiedCabins);
        if(ok){return true;}

        Tile rightTile = tile.getRight_side().getTile();
        ok = checkNearTile(tile, rightTile, occupiedCabins);
        if(ok){return true;}

        Tile topTile = tile.getTop_side().getTile();
        ok = checkNearTile(tile, topTile, occupiedCabins);
        if(ok){return true;}

        Tile bottomTile = tile.getBottom_side().getTile();
        return checkNearTile(tile, bottomTile, occupiedCabins);
    }

    private boolean checkNearTile(Tile tile, Tile nearTile, ArrayList<Tile> occupiedCabins){
        if(nearTile instanceof Cabin && (((Cabin) nearTile).getN_humans() > 0
                || ((Cabin) nearTile).isPurpleAlien() || ((Cabin) nearTile).isYellowAlien())){
            if(!occupiedCabins.contains(tile)) {occupiedCabins.add(tile); return true;}
        }

        if(nearTile instanceof CentralCabin && !(nearTile instanceof Cabin)
                && ((CentralCabin) nearTile).getN_humans() > 0){
            if(!occupiedCabins.contains(tile)) {occupiedCabins.add(tile); return true;}
        }
        return false;
    }

    private void removeCrew(ArrayList<Tile> occupiedCabins){
        for(Tile tile : occupiedCabins){
            if(tile instanceof Cabin){
                try {
                    ((Cabin)tile).decrementHumans();
                } catch (NoHumanToRemoveException e) {
                    Cabin cabin = ((Cabin) tile);
                    if(cabin.isYellowAlien()) cabin.removeYellowAlien();
                    else if(cabin.isPurpleAlien()) cabin.removePurpleAlien();
                }
            }
            else if(tile instanceof CentralCabin){
                if(((CentralCabin)tile).getN_humans() > 0){
                    ((CentralCabin)tile).decrementHumans();
                }
                else{
                    throw new NoHumanToRemoveException();
                }
            }
        }
    }

    @Override
    public String toString() {
        return "Epidemic " + super.toString();
    }
}
