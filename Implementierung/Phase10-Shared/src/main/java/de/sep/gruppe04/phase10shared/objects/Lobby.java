package de.sep.gruppe04.phase10shared.objects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Lobby implements Serializable {
    public final int id;
    public final String gameRoomName;
    public final String host;
    private final List<String> players = new ArrayList<>();

    /**
     * Erstellt eine neue Lobby
     * @param host Nutzer, der die Lobby geöffnet hat
     */
    public Lobby(String host) {
        id = 0; // TODO: Assign free id
        this.gameRoomName = "Spielraum von " + host;
        this.host = host;
    }

    /**
     * Fügt einen Spieler der Lobby hinzu
     * @param username Nutzer, der beigetreten ist
     */
    public void addPlayer(String username) {
        players.add(username);
    }

    /**
     * Entfernt einen Spieler, aus der Lobby
     * @param username Nutzer, der die Lobby verlassen hat
     */
    public void removePlayer(String username) {
        players.remove(username);
    }

    /**
     * Gibt die Anzahl an Spielern in der Lobby aus
     * @return Anzahl an Spielern
     */
    public int nrPlayer() {
        return players.size();
    }
}
