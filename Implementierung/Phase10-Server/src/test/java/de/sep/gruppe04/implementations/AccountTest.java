package de.sep.gruppe04.implementations;

import de.sep.gruppe04.database.DBPlayerManager;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.Stat;
import de.sep.gruppe04.utils.Logger;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

class AccountTest {
    private static Account account;

    private static MockedStatic<DBPlayerManager> dbPlayerManagerMock;
    private static MockedStatic<Logger> loggerMockedStatic;

    @BeforeAll
    public static void setup(){
        account = new Account();

        dbPlayerManagerMock = mockStatic(DBPlayerManager.class);
        loggerMockedStatic = mockStatic(Logger.class);
    }

    @AfterAll
    public static void teardown() {
        dbPlayerManagerMock.close();
        loggerMockedStatic.close();
    }

    @Test
    void deleteWorks() {
        // Nutzername ist in der Datenbank und gelöscht worden -> true

        // Given
        dbPlayerManagerMock.when(() -> DBPlayerManager.deleteUser("username")).thenReturn(true);

        // When
        boolean deleteResult = account.delete("username");

        // Then
        assertTrue(deleteResult);
    }

    @Test
    void deleteDoesNotWork() {
        // Nutzername war nicht in der Datenbank oder konnte nicht gelöscht werden -> false

        // Given
        dbPlayerManagerMock.when(() -> DBPlayerManager.deleteUser("noUsername")).thenReturn(false);

        // When
        boolean deleteResult = account.delete("noUsername");

        // Then
        assertFalse(deleteResult);
    }

    @Test
    void stats() {
        // Nutzername ist in der Datenbank und Stats werden abgefragt -> true

        // Given
        Stat stat = new Stat(1,2,3,0.5,"15s");
        Result<Stat> resultStats = new Result<>(stat);
        dbPlayerManagerMock.when(() -> DBPlayerManager.getStats("username")).thenReturn(resultStats);

        // When
        Result<Stat> statsResult = account.stats("username");

        // Then
        assertTrue(statsResult.isSuccess());
        assertEquals(stat, resultStats.getValue());
    }
}