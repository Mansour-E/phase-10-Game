package de.sep.gruppe04.objects;

import java.io.Serializable;

public record DockWithPlayers(Player player, Player otherPlayer) implements Serializable {
}
