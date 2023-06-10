package de.sep.gruppe04.phase10shared.objects;

import java.io.Serializable;

public record Stat(int nrPlayed, int nrWon, int nrLost, double winRate, String timePlayed) implements Serializable {
}
