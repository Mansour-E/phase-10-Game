package de.sep.gruppe04.phase10shared.objects;

import java.util.List;

public record StatePlayer(int hand, List<String> phase, Phase currentPhase, int points) {
}
