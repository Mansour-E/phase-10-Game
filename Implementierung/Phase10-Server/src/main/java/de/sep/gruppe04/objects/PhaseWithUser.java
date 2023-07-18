package de.sep.gruppe04.objects;

import de.sep.gruppe04.objects.Card;
import de.sep.gruppe04.objects.Player;

import java.io.Serializable;
import java.util.List;

public record PhaseWithUser(Player player, List<List<Card>> phaseToPlay) implements Serializable {

}
