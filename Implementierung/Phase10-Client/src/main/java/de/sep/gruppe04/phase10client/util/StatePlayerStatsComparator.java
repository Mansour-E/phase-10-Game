package de.sep.gruppe04.phase10client.util;

import de.sep.gruppe04.phase10shared.objects.StatePlayer;

import java.util.Comparator;

public class StatePlayerStatsComparator implements Comparator<StatePlayer> {
    /**
     * Vergleicht zwei StatePlayer und gibt aus, welche einen höheren Rang hat
     * @param o1 Das erste Objekt, welches verglichen werden soll
     * @param o2 Das zweite Objekt, welches verglichen werden soll
     * @return Einen Integer, welcher den höheren Rang angibt
     */
    @Override
    public int compare(StatePlayer o1, StatePlayer o2) {
        if (o1.currentPhase().getValue() > o2.currentPhase().getValue()) {
            return -1;
        } else if (o1.currentPhase().getValue() < o2.currentPhase().getValue()) {
            return 1;
        } else if (o1.points() < o2.points()) {
            return -1;
        } else if (o1.points() > o2.points()) {
            return 1;
        } else {
            return 0;
        }
    }
}
