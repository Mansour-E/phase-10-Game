package de.sep.gruppe04.objects;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class ServerGameRoom {
    private final List<Card> cards = new ArrayList<>(); // TODO: Hard-coded list mit allen karten im spiel
    private final LocalDateTime startTime;
    private int currentPlayer = 0;
    private Stack<Card> drawPile = new Stack<>();
    private Stack<Card> discardPile = new Stack<>();

    private List<Player> players;

    /**
     * Erstellt einen neuen Spielraum mit Spielern
     * @param players Eine Liste der Spieler, die sich im Raum befinden
     */
    public ServerGameRoom(List<Player> players) {
        this.startTime = LocalDateTime.now();
        this.players = players;
    }

    /**
     * Lässt einen Nutzer eine Karte ziehen
     * @param username Nutzer, der eine Karte zieht
     * @param fromDiscardPile Gibt an, ob vom Ablagestapel gezogen wurde
     */
    public void drawCard(String username, boolean fromDiscardPile) {
        // TODO
    }

    /**
     * Lässt einen Nutzer eine Karte ablegen
     * @param username Nutzer, der eine Karte ablegt
     * @param card Gibt an, welche Karte abgelegt wird
     */
    public void discardCard(String username, Card card) {
        // TODO
    }

    /**
     * Lässt einen Nutzer eine Karte an eine Phase anlegen
     * @param username Nutzer, der eine Karte ablegt
     * @param card Gibt an, welche Karte angelegt wird
     * @param usernameToDock Nutzer, an dessen Phase eine Karte angelegt wird
     */
    public void dockCard(String username, Card card, String usernameToDock) {
        // TODO
    }

    /**
     * Lässt einen Nutzer eine Phase ausspielen
     * @param username Nutzer, der eine Phase ausspielt
     * @param phaseToPlay Gibt an welche Karten als Phase ausgespielt werden sollen
     */
    public void playPhase(String username, List<Card> phaseToPlay) {
        // TODO
    }

    /**
     * Lässt einen Nutzer den Raum verlassen
     * @param username Nutzer, der den Raum verlässt
     */
    public void playerLeft(String username) {
        // TODO
    }
}
