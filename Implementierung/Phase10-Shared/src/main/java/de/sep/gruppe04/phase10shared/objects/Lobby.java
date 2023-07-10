package de.sep.gruppe04.phase10shared.objects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Lobby implements Serializable {
    public final String gameRoomName;
    public final String host;
    private final List<LobbyPlayer> player = new ArrayList<>();

    /**
     * Erstellt eine neue Lobby
     *
     * @param host Nutzer, der die Lobby geöffnet hat
     */
    public Lobby(String host) {
        this.gameRoomName = "Spielraum von " + host;
        this.host = host;

        player.add(new LobbyPlayer(host, false, false));
    }

    /**
     * Fügt einen Spieler der Lobby hinzu
     *
     * @param username Nutzer, der beigetreten ist
     */
    public void addPlayer(String username, boolean isBot, boolean isHard) {
        player.add(new LobbyPlayer(username, isBot, isHard));
    }

    /**
     * Entfernt einen Spieler, aus der Lobby
     *
     * @param username Nutzer, der die Lobby verlassen hat
     */
    public void removePlayer(String username) {
        LobbyPlayer playerToRemove = null;

        for (LobbyPlayer p : player) {
            if (p.username().equals(username)) {
                playerToRemove = p;
                break;
            }
        }

        if (playerToRemove != null) {
            player.remove(playerToRemove);
        }
    }

    /**
     * Gibt die Spieler in der Lobby aus
     *
     * @return Die Spieler in der Lobby
     */
    public List<LobbyPlayer> getPlayer() {
        return player;
    }
}
