package de.sep.gruppe04.phase10shared.objects;

import java.util.List;

public record GameState(String discardPile, List<StatePlayer> opponents, List<String> ownHand, List<String> ownPhase, Phase ownCurrentPhase, int ownPoints) {
}
