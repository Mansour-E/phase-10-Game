package de.sep.gruppe04.objects;

import java.io.Serializable;
import java.util.List;

public record PhaseWithUser(Player player, List<List<Card>> phaseToPlay) implements Serializable {

}
