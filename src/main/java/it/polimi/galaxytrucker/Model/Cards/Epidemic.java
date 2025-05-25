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

/**
 * Represents the Epidemic card, which is a specific type of card in the game.
 * The card implements an effect that triggers an epidemic scenario on players' boards.
 * During this effect, human crew members or aliens are removed from specific areas of the board.
 * The behavior considers various conditions such as cabin occupancy and proximity to other tiles.
 */
public class Epidemic extends Card{
    public Epidemic(CardLevel lvl, Boolean learning, CardType type, String image) {
        super(learning, type, image, lvl);
    }

    /**
     * Applies the effect of the Epidemic card in the game. This method analyzes
     * the game board for all players, identifies specific tile conditions,
     * and processes the actions associated with the Epidemic effect.
     *
     * @param ctx The context in which the effect is applied. Contains game
     *            state information such as the target player, the game board,
     *            and other relevant details required to execute the effect.
     */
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

    /**
     * Checks the surrounding tiles of the given tile in all four directions (left, right, top, bottom)
     * to determine if a connection with any nearby cabin exists and updates the occupied cabins list
     * if a connection is found.
     *
     * @param tile The tile for which the directional check is performed.
     * @param occupiedCabins A list of tiles representing cabins that have already been occupied.
     *                        This list is updated if a nearby tile meets the occupancy criteria.
     * @return true if a connection to a nearby cabin is found in any direction, false otherwise.
     */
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

    /**
     * Checks if a nearby tile satisfies specific conditions to classify it
     * as an occupied cabin and updates the provided list of occupied cabins
     * accordingly.
     *
     * @param tile          The tile that is being evaluated for proximity to an occupied cabin.
     * @param nearTile      The nearby tile that potentially satisfies the conditions of an occupied cabin.
     * @param occupiedCabins A list of tiles representing occupied cabins. It gets updated if the given tile meets the conditions.
     * @return true if the nearby tile meets the conditions of an occupied cabin and is successfully added to the occupied cabins list; false otherwise.
     */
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

    /**
     * Removes crew members from the provided list of occupied cabins. The method
     * iterates through the list of tiles and adjusts the crew count based on the
     * type of tile (Cabin or CentralCabin). If no crew members are available,
     * specific actions are handled, such as removing aliens or throwing an exception.
     *
     * @param occupiedCabins A list of tiles representing cabins (either Cabin or CentralCabin)
     *                       where crew members are to be removed.
     */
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
