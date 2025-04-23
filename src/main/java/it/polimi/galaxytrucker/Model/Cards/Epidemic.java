package it.polimi.galaxytrucker.Model.Cards;

import it.polimi.galaxytrucker.Model.Cards.Utils.EffectContext;
import it.polimi.galaxytrucker.Model.Enums.CardLevel;
import it.polimi.galaxytrucker.Model.Enums.CardType;
import it.polimi.galaxytrucker.Model.Game.Cardboard;
import it.polimi.galaxytrucker.Model.Game.Player;
import it.polimi.galaxytrucker.Model.Tiles.*;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.NoHumanToRemoveException;

import java.util.ArrayList;

public class Epidemic extends Card{
    public Epidemic(CardLevel lvl, Boolean learning, CardType type, String image) {
        super(learning, type, image, lvl);
    }

    @Override
    public void effect(EffectContext ctx) {
        for(Player target : ctx.getCardboard().getPlayers()){
            ArrayList<Tile> occupiedCabins = new ArrayList<Tile>();

            for(int row = 5; row < 10; row++){
                for(int col = 4; col < 11; col++){
                    Tile tile = target.getBoard().getCells()[row][col];

                    if(tile == null) { continue; }

                    if(tile instanceof Cabin && (((Cabin) tile).getN_humans() > 0
                            || ((Cabin) tile).isPurpleAlien() || ((Cabin) tile).isYellowAlien())){
                        checkDirections(tile, occupiedCabins);
                    }

                    if(tile instanceof CentralCabin && !(tile instanceof Cabin) && ((CentralCabin)tile).getN_humans() > 0){
                        checkDirections(tile, occupiedCabins);
                    }
                }
            }

            removeCrew(occupiedCabins);
        }
    }

    private void checkDirections(Tile tile, ArrayList<Tile> occupiedCabins){
        Tile leftTile = tile.getLeft_side().getTile();

        if(leftTile != null && leftTile instanceof Cabin && (((Cabin) leftTile).getN_humans() > 0
                || ((Cabin) leftTile).isPurpleAlien() || ((Cabin) leftTile).isYellowAlien())){
            if(!occupiedCabins.contains(tile)) {occupiedCabins.add(tile); return;}
        }

        if(leftTile != null && leftTile instanceof CentralCabin && !(leftTile instanceof Cabin)
                && ((CentralCabin) leftTile).getN_humans() > 0){
            if(!occupiedCabins.contains(tile)) {occupiedCabins.add(tile); return;}
        }


        Tile rightTile = tile.getRight_side().getTile();

        if(rightTile != null && rightTile instanceof Cabin && (((Cabin) rightTile).getN_humans() > 0
                || ((Cabin) rightTile).isPurpleAlien() || ((Cabin) rightTile).isYellowAlien())){
            if(!occupiedCabins.contains(tile)) {occupiedCabins.add(tile); return;}
        }

        if(rightTile != null && rightTile instanceof CentralCabin && !(rightTile instanceof Cabin)
                && ((CentralCabin) rightTile).getN_humans() > 0){
            if(!occupiedCabins.contains(tile)) {occupiedCabins.add(tile); return;}
        }


        Tile topTile = tile.getTop_side().getTile();

        if(topTile != null && topTile instanceof Cabin && (((Cabin) topTile).getN_humans() > 0
                || ((Cabin) topTile).isPurpleAlien() || ((Cabin) topTile).isYellowAlien())){
            if(!occupiedCabins.contains(tile)) {occupiedCabins.add(tile); return;}
        }

        if(topTile != null && topTile instanceof CentralCabin && !(topTile instanceof Cabin)
                && ((CentralCabin) topTile).getN_humans() > 0){
            if(!occupiedCabins.contains(tile)) {occupiedCabins.add(tile); return;}
        }


        Tile bottomTile = tile.getBottom_side().getTile();

        if(bottomTile != null && bottomTile instanceof Cabin && (((Cabin) bottomTile).getN_humans() > 0
                || ((Cabin) bottomTile).isPurpleAlien() || ((Cabin) bottomTile).isYellowAlien())){
            if(!occupiedCabins.contains(tile)) {occupiedCabins.add(tile); return;}
        }

        if(bottomTile != null && bottomTile instanceof CentralCabin && !(bottomTile instanceof Cabin)
                && ((CentralCabin) bottomTile).getN_humans() > 0){
            if(!occupiedCabins.contains(tile)) occupiedCabins.add(tile);
        }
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
