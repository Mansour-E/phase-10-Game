package de.sep.gruppe04.phase10client.util;

import de.sep.gruppe04.phase10client.objects.PlayerGameStats;
import de.sep.gruppe04.phase10client.objects.PlayerStatsListCell;
import de.sep.gruppe04.phase10shared.objects.Phase;
import de.sep.gruppe04.phase10shared.objects.StatePlayer;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StatePlayerStatsComparatorTest {
    StatePlayer player1 = new StatePlayer("user", 5, new ArrayList<>(), Phase.THREE, 10);
    StatePlayer player1clone = new StatePlayer("user", 5, new ArrayList<>(), Phase.THREE, 10);
    StatePlayer player2 = new StatePlayer("user", 5, new ArrayList<>(), Phase.SEVEN, 10);
    StatePlayer player3 = new StatePlayer("user", 5, new ArrayList<>(), Phase.THREE, 50);

    @Test
    void sameObjects() {
        StatePlayerStatsComparator comparator = new StatePlayerStatsComparator();

        assertEquals(0, comparator.compare(player1, player1clone));
    }

    @Test
    void phaseBigger() {
        StatePlayerStatsComparator comparator = new StatePlayerStatsComparator();

        assertEquals(1, comparator.compare(player2, player1));
    }

    @Test
    void phaseSmaller() {
        StatePlayerStatsComparator comparator = new StatePlayerStatsComparator();

        assertEquals(-1, comparator.compare(player1, player2));
    }

    @Test
    void pointsSmaller() {
        StatePlayerStatsComparator comparator = new StatePlayerStatsComparator();

        assertEquals(1, comparator.compare(player1, player3));
    }

    @Test
    void pointsBigger() {
        StatePlayerStatsComparator comparator = new StatePlayerStatsComparator();

        assertEquals(-1, comparator.compare(player3, player1));
    }
}