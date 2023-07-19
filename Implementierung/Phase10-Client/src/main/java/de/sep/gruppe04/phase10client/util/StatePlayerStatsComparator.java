package de.sep.gruppe04.phase10client.util;

import de.sep.gruppe04.phase10shared.objects.StatePlayer;

import java.util.Comparator;

public class StatePlayerStatsComparator implements Comparator<StatePlayer> {
    @Override
    public int compare(StatePlayer o1, StatePlayer o2) {
        if (o1.currentPhase().getValue() > o2.currentPhase().getValue()) {
            return 1;
        } else if (o1.currentPhase().getValue() < o2.currentPhase().getValue()) {
            return -1;
        } else if (o1.points() < o2.points()) {
            return 1;
        } else if (o1.points() > o2.points()) {
            return -1;
        } else {
            return 0;
        }
    }
}
