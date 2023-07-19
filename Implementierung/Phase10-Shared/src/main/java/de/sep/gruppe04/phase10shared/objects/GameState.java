package de.sep.gruppe04.phase10shared.objects;

import java.io.Serializable;
import java.util.List;

public record GameState(String host, String user, String discardPile, List<StatePlayer> opponents, Turn ownTurn,
                        List<String> ownHand, List<List<String>> ownPhase, Phase ownCurrentPhase,
                        int ownPoints) implements Serializable {
}
