package de.sep.gruppe04.objects;

import de.sep.gruppe04.phase10shared.objects.Phase;

import java.util.ArrayList;
import java.util.List;

public class Player {
    public final String username;
    public final boolean isBot;
    private List<Card> hand;
    private List<Card> phase;
    private Phase currentPhase;
    private int points;

    public Player (String username, boolean isBot) {
        this.username = username;
        this.isBot = isBot;
        this.hand = new ArrayList<>();
        this.phase = new ArrayList<>();
        this.currentPhase = Phase.ONE;
        this.points = 0;
    }

    public void updateHand(List<Card> newHand) {
        this.hand = newHand;
    }

    public void updatePhase(List<Card> newPhase) {
        this.phase = newPhase;
    }

    public void advancePhase() {
        Phase[] phases = Phase.values();
        int index = currentPhase.ordinal();
        int nextIndex = (index + 1) % phases.length;

        currentPhase = phases[nextIndex];
    }

    public void addPoints(int pointsToAdd) {
        points += pointsToAdd;
    }

    public List<Card> getHand() {
        return hand;
    }

    public List<Card> getPhase() {
        return phase;
    }

    public Phase getCurrentPhase() {
        return currentPhase;
    }

    public int getPoints() {
        return points;
    }
}
