package de.sep.gruppe04.objects;

import de.sep.gruppe04.phase10shared.objects.Phase;
import de.sep.gruppe04.phase10shared.objects.Turn;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Die Klasse "Player" repräsentiert alle Spieler im ServerGameRoom (einschließlich Bots und menschliche Spieler).
 * Player enthält die Attribute: "username","isBot","ownTurn","hand","phase","currentPhase" und "points".
 * "hand" bezeichnet die Karten im Besitz des Spielers.
 * "phase" repräsentiert die Karten, welche der Spieler gerade auf dem Tisch liegen hat.
 * "currentPhase" gibt an, in welcher "Phase" sich der Spieler gerade befindet.
 * "points" gibt die Anzahl der Punkte an, die der Spieler bisher erhalten hat.
 */
public class Player implements Serializable {
    public final String username;
    private Turn ownTurn;
    private List<Card> hand;
    private List<List<Card>> phase;
    private Phase currentPhase;
    private int points;

    /**
     * Erstellt ein neues Spieler-Objekt, für einen Spielraum
     *
     * @param username Name des Spielers
     */
    public Player(String username) {
        this.username = username;
        this.ownTurn = Turn.WAIT_FOR_TURN;
        this.hand = new ArrayList<>();
        this.phase = List.of(new ArrayList<>(), new ArrayList<>());
        this.currentPhase = Phase.ONE;
        this.points = 0;
    }

    /**
     * Führt eine Änderung des Status des Zugs durch
     *
     * @param ownTurn Der neue Status
     */
    public void updateOwnTurn(Turn ownTurn) {
        this.ownTurn = ownTurn;
    }

    /**
     * Führt eine Änderung der Handkarten durch
     *
     * @param newHand Die neue Hand
     */
    public void updateHand(List<Card> newHand) {
        this.hand = new ArrayList<>(newHand);
    }

    /**
     * Führt eine Änderung der ausgelegten Phase durch
     *
     * @param newPhase Die neue Phase
     */
    public void updatePhase(List<List<Card>> newPhase) {
        this.phase = new ArrayList<>(newPhase);
    }

    /**
     * Lässt den Spieler in die nächste Phase wechseln
     */
    public void advancePhase() {
        Phase[] phases = Phase.values();
        int index = currentPhase.ordinal();
        int nextIndex = (index + 1) % phases.length;

        currentPhase = phases[nextIndex];
    }

    /**
     * Fügt dem Spieler Punkte hinzu
     *
     * @param pointsToAdd Punkte, die hinzugefügt werden sollen
     */
    public void addPoints(int pointsToAdd) {
        points += pointsToAdd;
    }

    public Turn getOwnTurn() {
        return ownTurn;
    }

    /**
     * Gibt die aktuelle Hand des Spielers aus
     *
     * @return Aktuelle Hand
     */
    public List<Card> getHand() {
        return new ArrayList<>(hand);
    }

    /**
     * Gibt die aktuelle Phase des Spielers aus
     *
     * @return Aktuelle Phase (Liste)
     */
    public List<List<Card>> getPhase() {
        return List.of(new ArrayList<>(phase.get(0)), new ArrayList<>(phase.get(1)));
    }

    /**
     * Gibt an in welcher Phase, sich der Spieler befindet
     *
     * @return Aktuelle Phase (Zahl)
     */
    public Phase getCurrentPhase() {
        return currentPhase;
    }

    /**
     * Gibt die aktuellen Punkte des Spielers aus
     *
     * @return Aktuelle Punkte
     */
    public int getPoints() {
        return points;
    }
}
