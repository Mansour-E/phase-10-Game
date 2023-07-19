package de.sep.gruppe04.phase10shared.objects;

import java.io.Serializable;
import java.util.List;

public record StatePlayer(String username, int hand, List<List<String>> phase, Phase currentPhase,
                          int points) implements Serializable {
}
