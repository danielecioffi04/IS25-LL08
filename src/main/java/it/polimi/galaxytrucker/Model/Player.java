package it.polimi.galaxytrucker.Model;

import it.polimi.galaxytrucker.Enums.Color;

public class Player {
    private final String username;
    private Board board;
    private final Color color;
    private int position;
    private double score;

    public Player(String username, Board board, Color color, int position, double score) {
        this.username = username;
        this.board = board;
        this.color = color;
        this.position = position;
        this.score = score;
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

    public int getPosition() {
        return position;
    }

    public double getScore() {
        return score;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void updateScore(float val){
        //WIP
    }
}
