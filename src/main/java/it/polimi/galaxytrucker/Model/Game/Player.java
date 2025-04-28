package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Model.Enums.Color;

/**
 * Class that defines the Player's data and behaviour
 */
public class Player {
    private final String username;
    private Board board;
    private final Color color;
    private Integer position; //if position == null then the position has not been set yet
    private double score;
    private int credits;

    public Player(String username, Color color) {
        this.username = username;
        this.board = null;
        this.color = color;
        this.score = 0;
        this.credits = 0;
        this.position = null;
    }

    public String getUsername() {
        return username;
    }

    public Board getBoard() {
        return board;
    }

    public Color getColor() {
        return color;
    }

    public Integer getPosition() {
        return position;
    }

    public double getScore() {
        return score;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void incrementPosition(int steps, int module){
        this.position = (this.position + steps) % module;
    }

    public void decrementPosition(int steps, int module){
        this.position = (this.position - steps) % module;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    @Override
    public String toString() {
        return "Player{" +
                "username='" + username + '\'' +
                ", board=" + board +
                ", color=" + color +
                ", position=" + position +
                ", score=" + score +
                ", credits=" + credits +
                '}';
    }
}
