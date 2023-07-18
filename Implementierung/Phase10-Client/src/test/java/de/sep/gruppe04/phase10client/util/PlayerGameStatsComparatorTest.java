package de.sep.gruppe04.phase10client.util;

import de.sep.gruppe04.phase10client.objects.PlayerGameStats;
import de.sep.gruppe04.phase10client.objects.PlayerStatsListCell;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlayerGameStatsComparatorTest {
    PlayerStatsListCell cell1 = new PlayerStatsListCell(new PlayerGameStats("user", 1, 0));
    PlayerStatsListCell cell1clone = new PlayerStatsListCell(new PlayerGameStats("user", 1, 0));
    PlayerStatsListCell cell2 = new PlayerStatsListCell(new PlayerGameStats("user", 10, 0));
    PlayerStatsListCell cell3 = new PlayerStatsListCell(new PlayerGameStats("user", 1, 20));

    @Test
    void sameObjects() {
        PlayerGameStatsComparator comparator = new PlayerGameStatsComparator();

        assertEquals(0, comparator.compare(cell1, cell1clone));
    }

    @Test
    void phaseBigger() {
        PlayerGameStatsComparator comparator = new PlayerGameStatsComparator();

        assertEquals(1, comparator.compare(cell2, cell1));
    }

    @Test
    void phaseSmaller() {
        PlayerGameStatsComparator comparator = new PlayerGameStatsComparator();

        assertEquals(-1, comparator.compare(cell1, cell2));
    }

    @Test
    void pointsSmaller() {
        PlayerGameStatsComparator comparator = new PlayerGameStatsComparator();

        assertEquals(1, comparator.compare(cell1, cell3));
    }

    @Test
    void pointsBigger() {
        PlayerGameStatsComparator comparator = new PlayerGameStatsComparator();

        assertEquals(-1, comparator.compare(cell3, cell1));
    }
}