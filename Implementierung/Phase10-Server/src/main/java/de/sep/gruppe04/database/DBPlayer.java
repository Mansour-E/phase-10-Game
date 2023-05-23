package de.sep.gruppe04.database;

public class DBPlayer {
    private final String username;
    private final String password;
    private int gamesPlayed;
    private int gamesWon;
    private int timePlayed;


    public DBPlayer(String username, String password, int gamesPlayed, int gamesWon, int timePlayed) {
        this.username = username;
        this.password = password;
        this.gamesPlayed = gamesPlayed;
        this.gamesWon = gamesWon;
        this.timePlayed = timePlayed;
    }

    public DBPlayer(String username, String password) {
        this.username = username;
        this.password = password;
        this.gamesPlayed = 0;
        this.gamesWon = 0;
        this.timePlayed = 0;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public int getGamesWon() {
        return gamesWon;
    }

    public int getTimePlayed() {
        return timePlayed;
    }

    public void setGamesPlayed(int gamesPlayed) {
        this.gamesPlayed = gamesPlayed;
    }

    public void setGamesWon(int gamesWon) {
        this.gamesWon = gamesWon;
    }

    public void setTimePlayed(int timePlayed) {
        this.timePlayed = timePlayed;
    }
}
