package it.polimi.galaxytrucker.client.gui.menu;

public class LobbyInfo {
    private int players = 0;
    private String flightChoice = "";
    private String username = "";
    private String colorChoice = "";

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
        this.flightChoice = flightChoice;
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
