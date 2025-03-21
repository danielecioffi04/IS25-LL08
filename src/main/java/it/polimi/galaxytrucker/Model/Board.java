package it.polimi.galaxytrucker.Model;

import it.polimi.galaxytrucker.Model.Tiles.*;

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
    private double singleFirePower;
    private double totalFirePower;
    private int singleEnginePower;
    private int totalEnginePower;

    /**
     * Board constructor
     */
    public Board() {
        this.cells = new Tile[12][12];
        this.reservingComponent1 = null;
        this.reservingComponent2 = null;
        this.lostComponents = new ArrayList<>();
        this.singleEnginePower = 0;
        this.totalEnginePower = 0;
        this.singleFirePower = 0;
        this.totalFirePower = 0;
    }

    /**
     * addComponent adds a tile to the board
     * @param t it's the tile we're trying to insert in the board
     * @param row row
     * @param col column
     */
    public void addComponent(Tile t, int row, int col, int rotation){
        if(this.cells[row][col].checkPosition(row,col) && this.cells[row][col] != null){
            t.setRotation(rotation);
            this.cells[row][col] = t;
        }
        else{
            System.out.println("cell not available\n");
        }
    }

    /**
     * destroyComponent removes a tile from the board
     * @param t tile that got destroyed
     * @param row row
     * @param col column
     */
    public void destroyComponent(Tile t, int row, int col){
        if(this.cells[row][col] != null){
            addLostComponent(t);
            this.cells[row][col] = null;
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

    public double getSingleFirePower() {
        return singleFirePower;
    }

    public double getTotalFirePower() {
        return totalFirePower;
    }

    public int getSingleEnginePower() {
        return singleEnginePower;
    }

    public int getTotalEnginePower() {
        return totalEnginePower;
    }

    public void setSingleFirePower() {
        this.singleFirePower = countSingleFirePower();
    }

    public void setTotalFirePower() {
        this.totalFirePower = countTotalFirePower();
    }

    public void setSingleEnginePower() {
        this.singleEnginePower = countSingleEnginePower();
    }

    public void setTotalEnginePower() {
        this.totalEnginePower = countTotalEnginePower();
    }

    /**
     * counts the firepower of single cannons
     * @return firepower
     */
    public double countSingleFirePower(){
        double count = 0;
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                if(this.cells[i][j] instanceof SingleCannon){
                    count += ((SingleCannon) this.cells[i][j]).getFirepower();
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
                if(this.cells[i][j] instanceof DoubleCannon){
                    count += ((DoubleCannon)this.cells[i][j]).getFirepower();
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
                if(this.cells[i][j] instanceof SingleEngine){
                    count += ((SingleEngine) this.cells[i][j]).getPower();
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
                if(this.cells[i][j] instanceof DoubleEngine){
                    count+= ((DoubleEngine) this.cells[i][j]).getPower();
                }
            }
        }
        return count;
    }
}

