package de.sep.gruppe04.objects;

import java.security.PublicKey;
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

    public ServerGameRoom(List<Player> players) {
        this.startTime = LocalDateTime.now();
        this.players = players;
    }

    public void drawCard(String username, boolean fromDiscardPile) {

    }

    public void discardCard(String username, Card card) {

    }

    public void dockCard(String username, Card card, String usernameToDock) {

    }

    public void playPhase(String username, List<Card> phaseToPlay) {

    }

    public void playerLeft(String username) {

    }
}
