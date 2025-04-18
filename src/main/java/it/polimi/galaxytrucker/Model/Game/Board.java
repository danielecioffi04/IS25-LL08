package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Enums.CannonEngineType;
import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Enums.Direction;
import it.polimi.galaxytrucker.Model.Game.Exceptions.CellNotAvailableException;
import it.polimi.galaxytrucker.Model.Game.Exceptions.EmptyCellException;
import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidConnectorTypeException;
import it.polimi.galaxytrucker.Model.Game.Exceptions.InvalidTileInsertionException;
import it.polimi.galaxytrucker.Model.Tiles.*;
import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;

import java.util.ArrayList;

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

    /**
     * Board constructor
     */
    public Board(Color color) {
        this.cells = new Tile[12][12];
        this.reservingComponent1 = null;
        this.reservingComponent2 = null;
        this.lostComponents = new ArrayList<>();
        addComponent(new CentralCabin(
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                new Connector(3, null),
                color,
                null
        ), 7, 7, 0);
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

    //FAI REMOVETILE (USATO QUANDO CI SONO ERRORI NELLA COSTRUZIONE DELLA NAVE)
    //PER POI CAMBIARE I CONNETTORI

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
                if(this.cells[row][col] == tile){
                    this.cells[row][col] = null;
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

    /**
     * counts the firepower of single cannons
     * @return firepower
     */
    public double countSingleFirePower(){
        double count = 0;
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                if(this.cells[i][j] instanceof Cannon && ((Cannon) this.cells[i][j]).getType() == CannonEngineType.SINGLE){
                    count += ((Cannon) this.cells[i][j]).getFirepower();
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
     * counts the engine power of single engines
     * @return power
     */
    public int countSingleEnginePower(){
        int count = 0;
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                if(this.cells[i][j] instanceof Engine && ((Engine) this.cells[i][j]).getType() == CannonEngineType.SINGLE){
                    count += ((Engine) this.cells[i][j]).getPower();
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
                        count += 2;
                    }
                }
            }
        }
        return count;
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
    public boolean leftProtection(){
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
    public boolean rightProtection(){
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
    public boolean topProtection(){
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
    public boolean bottomProtection(){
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
     * Checks if the tile is inserted in a valid cell and that cells has nearby tiles
     * @param row
     * @param col
     * @return
     */
    public boolean checkPosition(int row, int col) {
        boolean validCellCondition = row >= 5 && row <= 9 && col >= 4 && col <= 10
                                        && (row != 5 || (col != 4 && col != 5 && col != 7 && col != 9 && col != 10))
                                        && (row != 6 || (col != 4 && col != 10))
                                        && (row != 9 || col != 7);

        if(!validCellCondition) return false;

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
                    return false;
                }

//                ArrayList<Tile> notConnected = new ArrayList<>();
//                if(!checkLostComponent(this.cells[row][col], notConnected)){
//                    return false;
//                }

                if(!isValidEngine(row, col)){
                    return false;
                }

                if(!isValidCannon(row, col)){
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
}

