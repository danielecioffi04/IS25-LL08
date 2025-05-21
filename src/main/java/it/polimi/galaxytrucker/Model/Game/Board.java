package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Cards.Utils.Meteor;
import it.polimi.galaxytrucker.Model.Enums.*;
import it.polimi.galaxytrucker.Model.Game.Exceptions.*;
import it.polimi.galaxytrucker.Model.Tiles.*;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.InvalidCannonToActivate;
import it.polimi.galaxytrucker.Model.Tiles.Exceptions.NoBatteryToRemoveException;
import it.polimi.galaxytrucker.Utils.CentralCabinImageParser;
import javafx.util.Pair;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Ship board, it contains the cells where the components will be placed, the reserving components and
 * an array of lost components
 */
public class Board {
    private static final String image = ""; //WIP
    private Tile[][] cells;
    private Tile reservingComponent1;
    private Tile reservingComponent2;
    private ArrayList<Tile> lostComponents;
    private int countLostComponents;
    private MatchType matchType;

    /**
     * Board constructor
     */
    public Board(Color color, MatchType matchType) {
        this.matchType = matchType;
        this.cells = new Tile[13][13];
        this.reservingComponent1 = null;
        this.reservingComponent2 = null;
        this.lostComponents = new ArrayList<>();
        this.countLostComponents = 0;

        String centralCabinImage = CentralCabinImageParser.parseColor(color);
        addComponent(TileDeck.getInstance().getTile(centralCabinImage), 7, 7, 0);
    }

    public int getCountLostComponents() {
        return countLostComponents;
    }

    public void setCountLostComponents(int n){
        this.countLostComponents = n;
    }

    /**
     * addComponent adds a tile to the board
     * @param t it's the tile we're trying to insert in the board
     * @param row row
     * @param col column
     */
    public void addComponent(Tile t, int row, int col, int rotation) throws CellNotAvailableException {
        if(checkPosition(row,col) && this.cells[row][col] == null){
            t.setRotation(rotation);
            this.cells[row][col] = t;
            updateConnAfterAdd(t, row, col);
        }
        else{
            throw new CellNotAvailableException();
        }
    }

    /**
     * updates all the connectors after a tile has been added
     * @param t tile
     * @param row row
     * @param col col
     * @throws InvalidTileInsertionException exc
     */
    private void updateConnAfterAdd(Tile t, int row, int col) throws InvalidTileInsertionException {
        if(t.getBottom_side().getNumber() != 0 && this.cells[row+1][col] != null) {
            if(this.cells[row+1][col].getTop_side().getNumber() != 0){
                t.getBottom_side().setTile(this.cells[row+1][col]);
                this.cells[row+1][col].getTop_side().setTile(t);
            }
        }

        if(t.getTop_side().getNumber() != 0 && this.cells[row-1][col] != null) {
            if(this.cells[row-1][col].getBottom_side().getNumber() != 0){
                t.getTop_side().setTile(this.cells[row-1][col]);
                this.cells[row-1][col].getBottom_side().setTile(t);
            }

        }

        if(t.getLeft_side().getNumber() != 0 && this.cells[row][col-1] != null) {
            if(this.cells[row][col-1].getRight_side().getNumber() != 0){
                t.getLeft_side().setTile(this.cells[row][col-1]);
                this.cells[row][col-1].getRight_side().setTile(t);
            }

        }

        if(t.getRight_side().getNumber() != 0 && this.cells[row][col+1] != null) {
            if(this.cells[row][col+1].getLeft_side().getNumber() != 0) {
                t.getRight_side().setTile(this.cells[row][col + 1]);
                this.cells[row][col+1].getLeft_side().setTile(t);
            }
        }
    }

    /**
     * removes a selected tile
     * @param row
     * @param col
     * @throws EmptyCellException
     */
    public void removeTile(int row, int col) throws EmptyCellException {
        if(this.cells[row][col] != null){
            updateConnAfterRem(row, col);
            this.cells[row][col] = null;
            this.countLostComponents++;
        }
        else{
            throw new EmptyCellException();
        }
    }

    /**
     * updates all the connectors after a tile has been removed
     * @param row
     * @param col
     * @throws InvalidTileInsertionException
     */

    private void updateConnAfterRem(int row, int col) throws InvalidTileInsertionException {
        if(this.cells[row][col].getRight_side().getTile() != null){
            this.cells[row][col].getRight_side().getTile().getLeft_side().setTile(null);
            this.cells[row][col].getRight_side().setTile(null);
        }

        if(this.cells[row][col].getLeft_side().getTile() != null){
            this.cells[row][col].getLeft_side().getTile().getRight_side().setTile(null);
            this.cells[row][col].getLeft_side().setTile(null);
        }

        if(this.cells[row][col].getTop_side().getTile() != null){
            this.cells[row][col].getTop_side().getTile().getBottom_side().setTile(null);
            this.cells[row][col].getTop_side().setTile(null);
        }

        if(this.cells[row][col].getBottom_side().getTile() != null){
            this.cells[row][col].getBottom_side().getTile().getTop_side().setTile(null);
            this.cells[row][col].getBottom_side().setTile(null);
        }

    }

    /**
     * destroyComponent removes a tile that has been destroyed from the board
     * @param row row
     * @param col column
     */
    public void destroyComponent(int row, int col) throws CellNotAvailableException {
        if(this.cells[row][col] == null){throw new CellNotAvailableException();}

        Tile t = this.cells[row][col];

        addLostComponent(t);

        ArrayList<Tile> lostRight = new ArrayList<>();
        ArrayList<Tile> lostLeft = new ArrayList<>();
        ArrayList<Tile> lostTop = new ArrayList<>();
        ArrayList<Tile> lostBottom = new ArrayList<>();

        changeConnAfterDest(t); //VEDI SE è IL CASO DI CAMBIARE ANCHE I CONNETTORI DELLA TESSERA DISTRUTTA

        boolean right = checkLostComponent(t.getRight_side().getTile(), lostRight);
        boolean left = checkLostComponent(t.getLeft_side().getTile(), lostLeft);
        boolean top = checkLostComponent(t.getTop_side().getTile(), lostTop);
        boolean bottom = checkLostComponent(t.getBottom_side().getTile(), lostBottom);

        if(!right){chainDestruction(lostRight);}
        if(!left){chainDestruction(lostLeft);}
        if(!top){chainDestruction(lostTop);}
        if(!bottom){chainDestruction(lostBottom);}

        this.cells[row][col] = null;
        this.countLostComponents++;
    }

    /**
     * recursive method that checks if there's a path to the central cabin
     * @param t tile that is being checked
     * @param tilesChecked list of already checked tiles
     * @return true or false
     */
    private boolean checkLostComponent(Tile t, ArrayList<Tile> tilesChecked) {
        if(t instanceof CentralCabin || t == null){
            return true;
        }

        boolean right, left, top, bottom;

        if(!tilesChecked.contains(t)){
            tilesChecked.add(t);
        }

        if(t.getRight_side().getTile() != null && !tilesChecked.contains(t.getRight_side().getTile())) {
            right = checkLostComponent(t.getRight_side().getTile(), tilesChecked);
        }
        else{
            right = false;
        }

        if(t.getLeft_side().getTile() != null && !tilesChecked.contains(t.getLeft_side().getTile())) {
            left = checkLostComponent(t.getLeft_side().getTile(), tilesChecked);
        }
        else{
            left = false;
        }

        if(t.getTop_side().getTile() != null && !tilesChecked.contains(t.getTop_side().getTile())) {
            top = checkLostComponent(t.getTop_side().getTile(), tilesChecked);
        }
        else{
            top = false;
        }

        if(t.getBottom_side().getTile() != null && !tilesChecked.contains(t.getBottom_side().getTile())) {
            bottom = checkLostComponent(t.getBottom_side().getTile(), tilesChecked);
        }
        else{
            bottom = false;
        }

        return right || left || top || bottom;
    }

    /**
     * this method changes the connectors of tiles that are close to the tile that has gotten destroyed
     * @param t destroyed tile
     * @throws InvalidTileInsertionException exc
     */

    private void changeConnAfterDest(Tile t) throws InvalidTileInsertionException {
        if(t.getTop_side().getTile() != null) {t.getTop_side().getTile().getBottom_side().setTile(null);}
        if(t.getRight_side().getTile() != null) {t.getRight_side().getTile().getLeft_side().setTile(null);}
        if(t.getLeft_side().getTile() != null) {t.getLeft_side().getTile().getRight_side().setTile(null);}
        if(t.getBottom_side().getTile() != null) {t.getBottom_side().getTile().getTop_side().setTile(null);}
    }

    /**
     * this method destroys all the tiles that don't have a path to the central cabin
     * @param tiles list of tiles
     */
    private void chainDestruction(ArrayList<Tile> tiles){
        for (Tile tile : tiles) {
            this.lostComponents.add(tile);
            deleteTileChain(tile);
        }
    }

    /**
     * deletes a tile from the board
     * @param tile tile to delete
     */

    private void deleteTileChain(Tile tile){
        for(int row = 5; row < 10; row++) {
            for (int col = 4; col < 11; col++) {
                if(this.cells[row][col] == tile && this.cells[row][col] != null){
                    this.cells[row][col] = null;
                    this.countLostComponents++;
                }
            }
        }
    }

    public Tile[][] getCells() {
        return cells;
    }

    public void setCells(Tile[][] cells) {
        this.cells = cells;
    }

    public Tile getReservingComponent1() {
        return reservingComponent1;
    }

    public void setReservingComponent1(Tile reservingComponent1) {
        this.reservingComponent1 = reservingComponent1;
    }

    public Tile getReservingComponent2() {
        return reservingComponent2;
    }

    public void setReservingComponent2(Tile reservingComponent2) {
        this.reservingComponent2 = reservingComponent2;
    }

    public ArrayList<Tile> getLostComponents() {
        return lostComponents;
    }

    public void setLostComponents(ArrayList<Tile> lostComponents) {
        this.lostComponents = lostComponents;
    }

    //potrebbe essere inutile, per ora lo tengo
    public void addLostComponent(Tile t){
        this.lostComponents.add(t);
    }

    public int countLostComponents(){
        return this.lostComponents.size();
    }

    private Pair<Integer, Integer> findRowCol(Tile tile){
        for(int i=0 ; i<13 ; i++){
            for(int j=0 ; j<13 ; j++){
                if(this.cells[i][j] == tile) return new Pair<>(i, j);
            }
        }
        return null;
    }

    private boolean checkEngines(){
        for(int row = 5; row < 10; row++) {
            for (int col = 4; col < 11; col++) {
                if(this.cells[row][col] instanceof Engine){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * counts the engine power of single engines
     * @return power
     */
    public int countSingleEnginePower(){
        int count = 0;
        for(int row = 0; row < 12; row++){
            for(int col = 0; col < 12; col++){
                if(this.cells[row][col] instanceof Engine && ((Engine) this.cells[row][col]).getType() == CannonEngineType.SINGLE){
                    count += ((Engine) this.cells[row][col]).getPower();
                }
                if(this.cells[row][col] instanceof Cabin && ((Cabin) this.cells[row][col]).isYellowAlien() && this.checkEngines()){
                    count += 2;
                }
            }
        }
        return count;
    }

    /**
     * counts the power of all the engines combined
     * @return power
     */
    public int countTotalEnginePower(){
        int count = countSingleEnginePower();
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                if(this.cells[i][j] instanceof Engine && ((Engine) this.cells[i][j]).getType() == CannonEngineType.DOUBLE){
                    count+= ((Engine) this.cells[i][j]).getPower();
                }
            }
        }
        return count;
    }

    /**
     * Activates an engine
     */
    public void activateEngine(int row, int col){
        if(!this.hasBatteries()) throw new NoBatteryToRemoveException();
        if(!(this.cells[row][col] instanceof Engine)) throw new InvalidTileToActivate();
        if(this.cells[row][col] instanceof Engine && ((Engine)this.cells[row][col]).getType() != CannonEngineType.DOUBLE) throw new InvalidEngineToActivate();
        if(((Engine)this.cells[row][col]).isActive()) throw new EngineAlreadyActive();
        this.useBatteries();

        ((Engine)this.cells[row][col]).setActive(true);
    }

    /**
     * Deactivates an engine
     */

    public void deactivateEngines(){
        for(int row = 5; row < 10; row++){
            for(int col = 4; col < 11; col++){
                if(this.cells[row][col] instanceof Engine && ((Engine)this.cells[row][col]).getType() == CannonEngineType.DOUBLE){
                    ((Engine)this.cells[row][col]).setActive(false);
                }
            }
        }
    }

    /**
     * Counts effective engine power (single + activated double engines)
     * @return
     */
    public int countEffectiveEnginePower(){
        int count = countSingleEnginePower();
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                if(this.cells[i][j] instanceof Engine && ((Engine) this.cells[i][j]).getType() == CannonEngineType.DOUBLE && ((Engine) this.cells[i][j]).isActive()){
                    count+= ((Engine) this.cells[i][j]).getPower();
                    ((Engine) this.cells[i][j]).setActive(false);
                }
            }
        }
        return count;
    }

    private boolean checkCannons(){
        for(int row = 5; row < 10; row++) {
            for (int col = 4; col < 11; col++) {
                if(this.cells[row][col] instanceof Cannon){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * counts the firepower of single cannons
     * @return firepower
     */
    public double countSingleFirePower(){
        double count = 0;
        for(int row = 5; row < 10; row++){
            for(int col = 4; col < 11; col++){
                if(this.cells[row][col] instanceof Cannon && ((Cannon) this.cells[row][col]).getType() == CannonEngineType.SINGLE){
                    count += ((Cannon) this.cells[row][col]).getFirepower();
                }
                if(this.cells[row][col] instanceof Cabin && ((Cabin) this.cells[row][col]).isPurpleAlien() && this.checkCannons()){
                    count += 2;
                }
            }
        }
        return count;
    }

    /**
     * counts the firepower of all the cannons combined
     * @return firepower
     */
    public double countTotalFirePower(){
        double count = countSingleFirePower();
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                if(this.cells[i][j] instanceof Cannon && ((Cannon) this.cells[i][j]).getType() == CannonEngineType.DOUBLE){
                    count += ((Cannon)this.cells[i][j]).getFirepower();
                }
            }
        }
        return count;
    }


    /**
     * Activates specified cannon with specified battery
     * @param row
     * @param col
     */

    public void activateCannon(int row, int col){
        if(!this.hasBatteries()) throw new NoBatteryToRemoveException();
        if(!(this.cells[row][col] instanceof Cannon)) throw new InvalidTileToActivate();
        if(this.cells[row][col] instanceof Cannon && ((Cannon)this.cells[row][col]).getType() != CannonEngineType.DOUBLE) throw new InvalidCannonToActivate();
        if(((Cannon)this.cells[row][col]).isActive()) throw new CannonAlreadyActive();
        this.useBatteries();

        ((Cannon)this.cells[row][col]).setActive(true);
    }

    /**
     * Deactivates all the double cannons that were active
     */

    public void deactivateCannons(){
        for(int row = 5; row < 10; row++){
            for(int col = 4; col < 11; col++){
                if(this.cells[row][col] instanceof Cannon && ((Cannon)this.cells[row][col]).getType() == CannonEngineType.DOUBLE){
                    ((Cannon)this.cells[row][col]).setActive(false);
                }
            }
        }
    }

    /**
     * Uses a battery
     */
    private void useBatteries(){
        for(int row = 5; row < 10; row++){
            for(int col = 4; col < 11; col++){
                if(this.cells[row][col] instanceof BatteryComponent && ((BatteryComponent) this.cells[row][col]).getN_batteries() > 0){
                    ((BatteryComponent) this.cells[row][col]).decrementBatteries();
                    return;
                }
            }
        }
    }

    /**
     * Counts effective firepower (single + activated double cannons)
     * @return
     */
    public double countEffectiveFirePower(){
        double count = countSingleFirePower();
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                if(this.cells[i][j] instanceof Cannon && ((Cannon) this.cells[i][j]).getType() == CannonEngineType.DOUBLE && ((Cannon) this.cells[i][j]).isActive()){
                    count += ((Cannon)this.cells[i][j]).getFirepower();
                    ((Cannon) this.cells[i][j]).setActive(false);
                }
            }
        }
        return count;
    }

    /**
     * counts the ship's crew
     * @return count
     */
    public int countShipCrew(){
        int count = 0;
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                if(this.cells[i][j] instanceof CentralCabin){
                    count += ((CentralCabin) this.cells[i][j]).getN_humans();
                }
                else if(this.cells[i][j] instanceof Cabin){
                    count += ((Cabin) this.cells[i][j]).getN_humans();
                    if(((Cabin) this.cells[i][j]).isPurpleAlien() || ((Cabin) this.cells[i][j]).isYellowAlien()){
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public boolean removeCrew(){
        if(this.removeAliens()) return true;
        return this.removeAstronauts();
    }

    private boolean removeAstronauts(){
        for(int row = 5; row < 10; row++){
            for(int col = 4; col < 11; col++){
                if(this.cells[row][col] instanceof Cabin && ((Cabin) this.cells[row][col]).getN_humans() > 0){
                    ((Cabin) this.cells[row][col]).decrementHumans();
                    return true;
                }
            }
        }
        if(((CentralCabin) this.cells[7][7]).getN_humans() > 0){
            ((CentralCabin) this.cells[7][7]).decrementHumans();
            return true;
        }
        return false;
    }

    private boolean removeAliens(){
        for(int row = 5; row < 10; row++){
            for(int col = 4; col < 11; col++){
                if(this.cells[row][col] instanceof Cabin && ((Cabin)this.cells[row][col]).isPurpleAlien()){
                    ((Cabin) this.cells[row][col]).removePurpleAlien();
                    return true;
                }
                if(this.cells[row][col] instanceof Cabin && ((Cabin)this.cells[row][col]).isYellowAlien()){
                    ((Cabin) this.cells[row][col]).removeYellowAlien();
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * checks if there are any batteries on the board
     * @return true if there's at least one battery, false instead
     */
    public boolean hasBatteries(){
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                if(this.cells[i][j] instanceof BatteryComponent){
                    if(((BatteryComponent) this.cells[i][j]).getN_batteries() != 0){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * checks if there's a shield that protects the left side
     * @return true or false
     */
    private boolean leftProtection(){
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                if(this.cells[i][j] instanceof Shield){
                    if(((Shield) this.cells[i][j]).isLeft_protected()) return true;
                }
            }
        }
        return false;
    }

    /**
     * checks if there's a shield that protects the right side
     * @return true or false
     */
    private boolean rightProtection(){
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                if(this.cells[i][j] instanceof Shield){
                    if(((Shield) this.cells[i][j]).isRight_protected()) return true;
                }
            }
        }
        return false;
    }

    /**
     * checks if there's a shield that protects the top side
     * @return true or false
     */
    private boolean topProtection(){
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                if(this.cells[i][j] instanceof Shield){
                    if(((Shield) this.cells[i][j]).isTop_protected()) return true;
                }
            }
        }
        return false;
    }

    /**
     * checks if there's a shield that protects the bottom side
     * @return true or false
     */
    private boolean bottomProtection(){
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                if(this.cells[i][j] instanceof Shield){
                    if(((Shield) this.cells[i][j]).isBottom_protected()) return true;
                }
            }
        }
        return false;
    }

    /**
     * Given a direction this method returns if the ship is protected
     * @param dir direction from which the ship is hit
     * @return whether the ship is protected or not
     */
    public boolean shieldProtection(Direction dir){
        if(!hasBatteries()) return false;
        if(dir == Direction.LEFT) return leftProtection();
        else if(dir == Direction.RIGHT) return rightProtection();
        else if(dir == Direction.UP) return topProtection();
        else return bottomProtection();
    }

    private Cannon findCannon(int trajectory, Direction direction){
        Cannon foundDoubleCannon = null;
        if(direction == Direction.UP || direction == Direction.DOWN){
            for(int i=0 ; i<13 ; i++){
                Tile temp = cells[i][trajectory];
                if(temp instanceof Cannon && ((Cannon) temp).getShootingDirection() == direction){
                    if(((Cannon) temp).getType() == CannonEngineType.SINGLE) return (Cannon) temp;
                    else foundDoubleCannon = (Cannon) temp;
                }
            }
        }
        else{
            for(int i=0 ; i<13 ; i++){
                Tile temp = cells[trajectory][i];
                if(temp instanceof Cannon && ((Cannon) temp).getShootingDirection() == direction){
                    if(((Cannon) temp).getType() == CannonEngineType.SINGLE) return (Cannon) temp;
                    else foundDoubleCannon = (Cannon) temp;
                }
            }
        }
        return foundDoubleCannon;
    }

    /**
     * Given a direction this method returns the cannon that protects that trajectory
     * @param trajectory
     * @param direction
     * @return
     */
    public Cannon cannonProtection(int trajectory, Direction direction){
        if(!hasBatteries()) return null;
        if(direction == Direction.UP || direction == Direction.DOWN) return findCannon(trajectory, direction);
        else{
            if(this.matchType == MatchType.LEVEL_TWO){
                Cannon firstRes = findCannon(trajectory-1, direction);
                Cannon secondRes = findCannon(trajectory, direction);
                Cannon thirdRes = findCannon(trajectory+1, direction);

                if(firstRes != null && firstRes.getType() == CannonEngineType.SINGLE) return firstRes;
                else if(secondRes != null && secondRes.getType() == CannonEngineType.SINGLE) return secondRes;
                else if (thirdRes != null && thirdRes.getType() == CannonEngineType.SINGLE) return thirdRes;

                if(firstRes != null) return firstRes;
                else if(secondRes != null) return secondRes;
                else return thirdRes;
            }
            else{
                return findCannon(trajectory, direction);
            }
        }
    }

    /**
     * Checks if the tile is inserted in a valid cell and that cells has nearby tiles
     * @param row
     * @param col
     * @return
     */
    public boolean checkPosition(int row, int col) {
        boolean validCellConditionLevelTwo = row >= 5 && row <= 9 && col >= 4 && col <= 10
                                        && (row != 5 || (col != 4 && col != 5 && col != 7 && col != 9 && col != 10))
                                        && (row != 6 || (col != 4 && col != 10))
                                        && (row != 9 || col != 7);

        boolean validCellConditionLearning = row >= 5 && row <= 9 && col >= 5 && col <= 9
                                            && (row != 5 || (col != 5 && col != 6 && col != 8 && col != 9))
                                            && (row != 6 || (col != 5 && col != 9))
                                            && (row != 9 || col != 7);

        if(matchType == MatchType.LEVEL_TWO && !validCellConditionLevelTwo) return false;
        if(matchType == MatchType.LEARNING && !validCellConditionLearning) return false;

        boolean connectedCell = this.cells[row+1][col] != null || this.cells[row][col+1] != null
                                || this.cells[row-1][col] != null || this.cells[row][col-1] != null;

        boolean centralCabin = row == 7 && col == 7;

        return centralCabin || connectedCell;
    }

    /**
     * checks if there is any error on the board
     * @return true if the board is ok, false if not
     */
    public boolean checkErrors() {
        for(int row = 5; row < 10; row++){
            for(int col = 4; col < 11; col++){
                if(this.cells[row][col] == null){
                    continue;
                }

                if(!checkConnectors(row, col)){
                    System.out.println("Cause (checkConnectors = false): "+ row + "-" + col);
                    System.out.println(getCells()[row][col].getImage());
                    return false;
                }

                ArrayList<Tile> notConnected = new ArrayList<>();
                if(!checkLostComponent(this.cells[row][col], notConnected)){
                    System.out.println("Cause (checkLostComponent = false): "+ row + "-" + col);
                    System.out.println(getCells()[row][col].getImage());
                    return false;
                }

                if(!isValidEngine(row, col)){
                    System.out.println("Cause (isValidEngine = false): "+ row + "-" + col);
                    System.out.println(getCells()[row][col].getImage());
                    return false;
                }

                if(!isValidCannon(row, col)){
                    System.out.println("Cause (isValidCannon = false): "+ row + "-" + col);
                    System.out.println(getCells()[row][col].getImage());
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * checks if the connectors of a tile are all ok
     * @param row row
     * @param col column
     * @return true or false
     */

    private boolean checkConnectors(int row, int col){
        if(this.cells[row][col+1] != null){
            int rightNumber = this.cells[row][col].getRight_side().getNumber();
            int leftNumberNext = this.cells[row][col + 1].getLeft_side().getNumber();

            if (!isValidConnectors(rightNumber, leftNumberNext)) {return false;}
        }

        if(this.cells[row][col-1] != null){
            int leftNumber = this.cells[row][col].getLeft_side().getNumber();
            int rightNumberNext = this.cells[row][col - 1].getRight_side().getNumber();

            if(!isValidConnectors(leftNumber, rightNumberNext)) {return false;}
        }

        if(this.cells[row - 1][col] != null){
            int topNumber = this.cells[row][col].getTop_side().getNumber();
            int bottomNumberNext = this.cells[row - 1][col].getBottom_side().getNumber();

            if(!isValidConnectors(topNumber, bottomNumberNext)) {return false;}
        }

        if (this.cells[row + 1][col] != null) {
            int bottomNumber = this.cells[row][col].getBottom_side().getNumber();
            int topNumberNext = this.cells[row + 1][col].getTop_side().getNumber();

            if(!isValidConnectors(bottomNumber, topNumberNext)) {return false;}
        }
        return true;
    }

    /**
     * checks if two tiles are connected correctly
     * @param a tile1's connector
     * @param b tile2's connector
     * @return true or false
     */
    private boolean isValidConnectors(int a, int b){
        return (a == 3 && b != 0) || (b == 3 && a != 0) || a == b;
    }

    /**
     * checks the direction of an engine and if there's something right below
     * @param row row
     * @param col column
     * @return true or false
     */
    private boolean isValidEngine(int row, int col){
        if(this.cells[row][col] instanceof Engine) {
            return ((Engine) this.cells[row][col]).getDirection() == Direction.UP && this.cells[row + 1][col] == null;
        }

        return true;
    }

    /**
     * checks if there's something in the square right in front of the cannon barrel
     * @param row row
     * @param col column
     * @return true or false
     */

    private boolean isValidCannon(int row, int col){
        if(this.cells[row][col] instanceof Cannon) {
            if(((Cannon) this.cells[row][col]).getShootingDirection() == Direction.UP){
                return this.cells[row-1][col] == null;
            }
            if(((Cannon) this.cells[row][col]).getShootingDirection() == Direction.LEFT){
                return this.cells[row][col-1] == null;
            }
            if(((Cannon) this.cells[row][col]).getShootingDirection() == Direction.RIGHT){
                return this.cells[row][col+1] == null;
            }
            if(((Cannon) this.cells[row][col]).getShootingDirection() == Direction.DOWN){
                return this.cells[row+1][col] == null;
            }
        }
        return true;
    }

    /**
     * counts exposed connectors
     * @return count
     */
    public int countExposedConnectors(){
        int count = 0;

        for(int i = 5; i < 10; i++) {
            for (int j = 4; j < 11; j++) {
                if (this.cells[i][j] == null) {
                    continue;
                }

                if(this.cells[i][j].getRight_side().getTile() == null && this.cells[i][j].getRight_side().getNumber() != 0){
                    count++;
                }

                if(this.cells[i][j].getLeft_side().getTile() == null && this.cells[i][j].getLeft_side().getNumber() != 0){
                    count++;
                }

                if(this.cells[i][j].getTop_side().getTile() == null && this.cells[i][j].getTop_side().getNumber() != 0){
                    count++;
                }

                if(this.cells[i][j].getBottom_side().getTile() == null && this.cells[i][j].getBottom_side().getNumber() != 0){
                    count++;
                }
            }
        }

        return count;
    }

    /**
     * Finds the first tile that gets hit by meteor
     * @param trajectory trajectory of the meteor
     * @param direction direction of the meteor
     * @return the first tile to be hit by the meteor (null if there are no tiles)
     */
    public Tile findFirstHitTile(int trajectory, Direction direction){
        switch(direction){
            case Direction.LEFT:
                for(int i=0 ; i<13 ; i++){
                    if(cells[trajectory][i] != null) return cells[trajectory][i];
                }
                break;

            case Direction.RIGHT:
                for(int i=12 ; i>=0 ; i--){
                    if(cells[trajectory][i] != null) return cells[trajectory][i];
                }
                break;

            case Direction.UP:
                for(int i=0 ; i<13 ; i++){
                    if(cells[i][trajectory] != null) return cells[i][trajectory];
                }
                break;

            case Direction.DOWN:
                for(int i=12 ; i>=0 ; i--){
                    if(cells[i][trajectory] != null) return cells[i][trajectory];
                }
                break;
        }
        System.out.println("No tile hit from direction "+ direction);
        return null; //no tile found
    }

    /**
     * Method that returns the type of protection when meteor hits the ship
     * @param trajectory from where (dice result)
     * @param meteor type of meteor (meteor or asteroid) that hits the ship
     * @return ProtectionType
     */
    public ProtectionType isTileProtected(int trajectory, Meteor meteor, Tile target){
        if(meteor.getType() == MeteorType.ASTEROID && !meteor.isBig()){
            if(target.getSide(meteor.getDirection()).getNumber() == 0) return ProtectionType.NOT_EXPOSED_CONNECTOR;
            else if(shieldProtection(meteor.getDirection())) return ProtectionType.SHIELD;
        }

        if(meteor.getType() == MeteorType.ASTEROID && meteor.isBig()){
            Cannon res = cannonProtection(trajectory, meteor.getDirection());
            if(res == null) return ProtectionType.NOT_PROTECTED;
            else if(res.getType() == CannonEngineType.SINGLE) return ProtectionType.SINGLE_CANNON;
            else return ProtectionType.DOUBLE_CANNON;
        }

        if(meteor.getType() == MeteorType.METEOR && !meteor.isBig()){
            if(shieldProtection(meteor.getDirection())) return ProtectionType.SHIELD;
        }

        return ProtectionType.NOT_PROTECTED;
    }

    /**
     * this method manages meteors
     * @param trajectory trajectory of the meteor
     * @param meteor meteor
     */
    public void meteorHit(int trajectory, Meteor meteor, boolean ok){
        Tile target = findFirstHitTile(trajectory, meteor.getDirection());
        Pair<Integer, Integer> rowCol = findRowCol(target);
        int row = rowCol.getKey();
        int col = rowCol.getValue();

        ProtectionType protectionType = isTileProtected(trajectory, meteor, target);

        if(protectionType == ProtectionType.NOT_PROTECTED){
            destroyComponent(row, col);
            return;
        }

        if(protectionType == ProtectionType.SHIELD || protectionType == ProtectionType.DOUBLE_CANNON){
            if(!ok) destroyComponent(row, col);
            else{
                useBatteries();
            }
        }
    }

    /**
     * this method removes goods from the ship of whoever loses to Smugglers
     * @param colorToCheck color of the goods to remove
     * @param goodsToRemove number of goods to remove
     * @return it returns the number of goods removed
     */
    public int goodsToRemove(Color colorToCheck, int goodsToRemove){
        int goodsRemoved = 0;

        for(int row = 5; row < 10; row++) {
            for (int col = 4; col < 11; col++) {
                if(goodsRemoved == goodsToRemove) break;

                if(this.cells[row][col] instanceof CargoHold){
                    HashMap<Color, Integer> goods = ((CargoHold) this.cells[row][col]).getGoods();
                    for(Color c : goods.keySet()){
                        if(c == colorToCheck && goods.get(c) > 0){
                            goods.put(c, goods.get(c)-1);
                            goodsRemoved++;
                        }
                    }
                }
            }
        }

        return goodsRemoved;
    }

    /**
     * adds a box of goods to the board
     * @param color color of the box to add
     */
    public void placeGoods(Color color){
        for(int row = 5; row < 10; row++){
            for(int col = 4; col < 11; col++){
                Tile tile = this.cells[row][col];

                if(color == Color.GREEN && tile instanceof CargoHold && ((CargoHold) tile).countGoods() < ((CargoHold) tile).getN_slots()){
                    ((CargoHold) tile).addGood(color);
                    return;
                }

                if(color == Color.RED && tile instanceof SpecialCargoHold && ((SpecialCargoHold) tile).countGoods() < ((SpecialCargoHold) tile).getN_slots()){
                    ((SpecialCargoHold) tile).addGood(color);
                    return;
                }

                if((color == Color.YELLOW || color == Color.BLUE) && tile instanceof NormalCargoHold &&
                        ((NormalCargoHold)tile). countGoods() < ((NormalCargoHold)tile).getN_slots()){
                    ((NormalCargoHold) tile).addGood(color);
                    return;
                }
            }
        }
    }

    /**
     * this method remove batteries from the ship if there aren't enough boxes to remove
     * @param batteriesToRemove number of batteries to remove
     */
    public void removeBatteries(int batteriesToRemove){
        int batteriesRemoved = 0;

        for(int row = 5; row < 10; row++) {
            for (int col = 4; col < 11; col++) {
                if(batteriesRemoved == batteriesToRemove) return;
                if(this.cells[row][col] instanceof BatteryComponent && ((BatteryComponent) this.cells[row][col]).getN_batteries() > 0){
                    while(((BatteryComponent) this.cells[row][col]).getN_batteries() > 0 && batteriesRemoved < batteriesToRemove){
                        ((BatteryComponent) this.cells[row][col]).decrementBatteries();
                        batteriesRemoved++;
                    }
                }
            }
        }
    }

    public void reserveComponent(Tile tile){
       if(this.reservingComponent1 == null){
           this.reservingComponent1 = tile;
       }
       else if(this.reservingComponent2 == null){
           this.reservingComponent2 = tile;
       }
       else{
           throw new ReserveComponentsAlreadyFull();
       }

    }

    public void fillShip(){
        boolean yellowAlien = false;
        boolean purpleAlien = false;

        for(Tile[] a : cells){
            for(Tile t : a){
                if(t instanceof Cabin){
                    LifeSupportSystem nearLifeSupport = null;
                    if(t.getRight_side().getTile() instanceof LifeSupportSystem) nearLifeSupport = (LifeSupportSystem) t.getRight_side().getTile();
                    else if(t.getLeft_side().getTile() instanceof LifeSupportSystem) nearLifeSupport = (LifeSupportSystem) t.getLeft_side().getTile();
                    else if(t.getTop_side().getTile() instanceof LifeSupportSystem) nearLifeSupport = (LifeSupportSystem) t.getTop_side().getTile();
                    else if(t.getBottom_side().getTile() instanceof LifeSupportSystem) nearLifeSupport = (LifeSupportSystem) t.getBottom_side().getTile();

                    if(nearLifeSupport == null || (purpleAlien && yellowAlien)) ((Cabin) t).setN_humans(2);
                    else if(nearLifeSupport != null && nearLifeSupport.getColor() == Color.PURPLE && !purpleAlien){
                        purpleAlien = true;
                        ((Cabin) t).insertPurpleAlien();
                    }
                    else if(nearLifeSupport != null && nearLifeSupport.getColor() == Color.PURPLE && purpleAlien) ((Cabin) t).setN_humans(2);
                    else if(nearLifeSupport != null && nearLifeSupport.getColor() == Color.YELLOW && !yellowAlien){
                        yellowAlien = true;
                        ((Cabin) t).insertYellowAlien();
                    }
                    else if(nearLifeSupport != null && nearLifeSupport.getColor() == Color.YELLOW && yellowAlien) ((Cabin) t).setN_humans(2);
                }
                else if(t instanceof CentralCabin){
                    ((CentralCabin) t).setN_humans(2);
                }
            }
        }
    }

    public int saleOfGoods(){
        int count = 0;

        for(int row = 5; row < 10; row++) {
            for (int col = 4; col < 11; col++) {
                if(this.cells[row][col] instanceof CargoHold){
                    HashMap<Color, Integer> goods = ((CargoHold)this.cells[row][col]).getGoods();
                    for(Color c : goods.keySet()){
                        if(c == Color.RED){count += 4*goods.get(c);}
                        else if(c == Color.YELLOW){count += 3*goods.get(c);}
                        else if(c == Color.GREEN){count += 2*goods.get(c);}
                        else{count += goods.get(c);}
                    }
                }
            }
        }

        return count;
    }
}

