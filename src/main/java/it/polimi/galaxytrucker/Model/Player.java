package it.polimi.galaxytrucker.Model;

import it.polimi.galaxytrucker.Enums.Color;

public class Player {
    private final String username;
    private Board board;
    private final Color color;
    private int position;
    private double score;
    private int credits;

    public Player(String username, Board board, Color color, int position, double score, int credits) {
        this.username = username;
        this.board = board;
        this.color = color;
        this.position = position;
        this.score = score;
        this.credits = credits;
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

    public void setPosition(int steps) {
        this.position = (position + steps) % 24; //to revise
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }
}
