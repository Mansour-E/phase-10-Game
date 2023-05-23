package de.sep.gruppe04.phase10shared.objects;

import java.util.ArrayList;
import java.util.List;

public class Lobby {
    public final int id;
    public final String gameRoomName;
    public final String host;
    private final List<String> players = new ArrayList<>();

    public Lobby(String host) {
        id = 0; // TODO: Assign free id
        this.gameRoomName = "Spielraum von " + host;
        this.host = host;
    }

    public void addPlayer(String username) {
        players.add(username);
    }

    public void removePlayer(String username) {
        players.remove(username);
    }

    public int nrPlayer() {
        return players.size();
    }
}
