package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Enums.Color;

public class Player {
    private final String username;
    private Board board;
    private final Color color;
    private int position;
    private double score;
    private int credits;

    public Player(String username, Color color) {
        this.username = username;
        this.board = new Board();
        this.color = color;
        this.score = 0;
        this.credits = 0;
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
