package it.polimi.galaxytrucker.GUI.menu;

import java.io.Serializable;

public class LobbyInfo implements Serializable {
    private int players = 0;
    private String flightChoice = "";
    private String username = "";
    private String colorChoice = "";

    public LobbyInfo() {
    }

    public LobbyInfo(int players, String flightChoice, String username, String colorChoice) {
        this.players = players;
        this.flightChoice = flightChoice;
        this.username = username;
        this.colorChoice = colorChoice;
    }

    public int getPlayers() {
        return players;
    }

    public void setPlayers(int players) {
        this.players = players;
    }

    public String getFlightChoice() {
        return flightChoice;
    }

    public void setFlightChoice(String flightChoice) {
        if(flightChoice.equals("Test flight")) this.flightChoice = "learning";
        else this.flightChoice = "level two";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getColorChoice() {
        return colorChoice;
    }

    public void setColorChoice(String colorChoice) {
        this.colorChoice = colorChoice;
    }

    @Override
    public String toString() {
        return "LobbyInfo{" +
                "players=" + players +
                ", flightChoice='" + flightChoice + '\'' +
                ", username='" + username + '\'' +
                ", colorChoice='" + colorChoice + '\'' +
                '}';
    }
}
