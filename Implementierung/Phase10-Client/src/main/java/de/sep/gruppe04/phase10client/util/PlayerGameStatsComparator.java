package de.sep.gruppe04.phase10client.util;

import de.sep.gruppe04.phase10client.objects.PlayerStatsListCell;

import java.util.Comparator;

public class PlayerGameStatsComparator implements Comparator<PlayerStatsListCell> {

    /**
     * Vergleicht zwei PlayerStatsListCells und gibt aus, welche einen höheren Rang hat
     * @param o1 Das erste Objekt, welches verglichen werden soll
     * @param o2 Das zweite Objekt, welches verglichen werden soll
     * @return Einen Integer, welcher den höheren Rang angibt
     */
    @Override
    public int compare(PlayerStatsListCell o1, PlayerStatsListCell o2) {
        if (o1.player.phase() > o2.player.phase()) {
            return -1;
        } else if (o1.player.phase() < o2.player.phase()) {
            return 1;
        } else if (o1.player.points() < o2.player.points()) {
            return -1;
        } else if (o1.player.points() > o2.player.points()) {
            return 1;
        } else {
            return 0;
        }
    }
}
