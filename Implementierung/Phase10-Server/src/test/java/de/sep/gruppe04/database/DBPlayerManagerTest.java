package de.sep.gruppe04.database;

import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.Stat;
import de.sep.gruppe04.utils.Hashing;
import de.sep.gruppe04.utils.Logger;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DBPlayerManagerTest {
    static JDBCPlayerDAO jdbcPlayerDAO;
    static DBPlayerManager manager;

    private static MockedStatic<Hashing> hashingMockedStatic;
    private static MockedStatic<Logger> loggerMockedStatic;


    @BeforeAll
    static void setup() {
        jdbcPlayerDAO = mock(JDBCPlayerDAO.class);
        hashingMockedStatic = mockStatic(Hashing.class);
        loggerMockedStatic = mockStatic(Logger.class);
    }

    @AfterAll
    public static void teardown() {
        hashingMockedStatic.close();
        loggerMockedStatic.close();
    }

    @BeforeEach
    void setupEach() {
        manager = new DBPlayerManager(jdbcPlayerDAO);
    }

    @Test
    void verifyPassword() {
        // Testet verifyPassword für User mit richtigen Daten

        // Given
        when(jdbcPlayerDAO.select("username")).thenReturn(new DBPlayer("username", "password", 100, 100, 10000));
        hashingMockedStatic.when(() -> Hashing.hashPassword("password")).thenReturn("password");
        hashingMockedStatic.when(() -> Hashing.verifyPassword("password", "password")).thenReturn(true);

        // When
        boolean userAndPasswordVerified = manager.verifyPassword("username", "password");

        // Then
        assertTrue(userAndPasswordVerified);
    }

    @Test
    void verifyPasswordPlayerNotFound() {
        // Testet verifyPassword für nicht vorhandenen User

        // Given
        when(jdbcPlayerDAO.select("username")).thenReturn(null);

        // When
        boolean noUser = manager.verifyPassword("username", "password");

        // Then
        assertFalse(noUser);
    }

    @Test
    void verifyPasswordWrongData() {
        // Testet verifyPassword für User mit falschen Daten

        // Given
        when(jdbcPlayerDAO.select("username")).thenReturn(new DBPlayer("username", "password", 100, 100, 10000));
        when(jdbcPlayerDAO.select("usernameFalse")).thenReturn(new DBPlayer("username", "passwordFalse", 69, 42, 42069));
        hashingMockedStatic.when(() -> Hashing.hashPassword("password")).thenReturn("password");
        hashingMockedStatic.when(() -> Hashing.hashPassword("passwordFalse")).thenReturn("passwordFalse");
        hashingMockedStatic.when(() -> Hashing.verifyPassword("password", "password")).thenReturn(true);
        hashingMockedStatic.when(() -> Hashing.verifyPassword(anyString(), anyString())).thenReturn(false);

        // When
        boolean userFalsePasswordVerified = manager.verifyPassword("usernameFalse", "password");
        boolean userVerifiedPasswordFalse = manager.verifyPassword("username", "passwordFalse");
        boolean userAndPasswordNotVerified = manager.verifyPassword("usernameFalse", "passwordFalse");

        // Then
        assertFalse(userFalsePasswordVerified);
        assertFalse(userVerifiedPasswordFalse);
        assertFalse(userAndPasswordNotVerified);
    }

    @Test
    void registerNewUser() {
        // Nutzer mit freiem Namen wird registriert

        // Given
        when(jdbcPlayerDAO.select("newUsername")).thenReturn(null, new DBPlayer("newUsername", "newPassword", 0, 0, 0));

        // When
        Result<Integer> userRegistered = manager.registerNewUser("newUsername", "newPassword");

        // Then
        assertTrue(userRegistered.isSuccess());
    }

    @Test
    void registerUserAlreadyRegistered() {
        // Da der Name vergeben ist, wird der Nutzer nicht registriert

        // Given
        when(jdbcPlayerDAO.select("username")).thenReturn(new DBPlayer("username", "password", 100, 100, 10000));

        // When
        Result<Integer> userAlreadyRegistered = manager.registerNewUser("username", "password");

        // Then
        assertFalse(userAlreadyRegistered.isSuccess());
        assertEquals("Dieser Nutzername ist bereits vergeben", userAlreadyRegistered.getError());
    }

    @Test
    void registerUserErrorDuringInsert() {
        // Fehler während Insert -> nutzer wurde nicht registriert

        // Given
        when(jdbcPlayerDAO.select("nullUser")).thenReturn(null);

        // When
        Result<Integer> userNotRegistered = manager.registerNewUser("nullUser", "");

        // Then
        assertFalse(userNotRegistered.isSuccess());
        assertEquals("Es ist ein Fehler beim Erstellen aufgetreten. Bitte versuchen Sie es später noch einmal", userNotRegistered.getError());
    }

    @Test
    void deleteUser() {
        // Nutzer wird aus Datenbank gelöscht

        // Given
        when(jdbcPlayerDAO.select("username")).thenReturn(null);

        // When
        boolean userDeleted = manager.deleteUser("username");

        // Then
        assertTrue(userDeleted);
    }

    @Test
    void deleteUserDeleteFailed() {
        // Nutzer konnte aus Datenbank gelöscht werden

        // Given
        when(jdbcPlayerDAO.select("username")).thenReturn(new DBPlayer("username", "password", 100, 100, 10000));

        // When
        boolean userDeleted = manager.deleteUser("username");

        // Then
        assertFalse(userDeleted);
    }

    @Test
    void getStatsExists() {
        // Nutzer ist in Datenbank vorhanden -> Stats werden abgerufen

        // Given
        when(jdbcPlayerDAO.select("username")).thenReturn(new DBPlayer("username", "password", 100, 100, 0));
        Stat stat = new Stat(100, 100, 0, 1.0, "00:00:00");

        //When
        Result<Stat> userExists = manager.getStats("username");

        // Then
        assertTrue(userExists.isSuccess());
        assertEquals(stat, userExists.getValue());
    }

    @Test
    void getStatsExistsNoGamesPlayed() {
        // Nutzer ist in Datenbank vorhanden -> Stats werden abgerufen

        // Given
        when(jdbcPlayerDAO.select("username")).thenReturn(new DBPlayer("username", "password", 0, 0, 0));
        Stat stat = new Stat(0, 0, 0, 0.0, "00:00:00");

        //When
        Result<Stat> userExists = manager.getStats("username");

        // Then
        assertTrue(userExists.isSuccess());
        assertEquals(stat, userExists.getValue());
    }

    @Test
    void getStatsNull() {
        // Nutzer ist nicht in Datenbank vorhanden -> Leere Stats werden zurückgegeben

        // Given
        when(jdbcPlayerDAO.select("nullUser")).thenReturn(null);

        // When
        Result<Stat> userNotExists = manager.getStats("nullUser");

        // Then
        assertFalse(userNotExists.isSuccess());
        assertEquals("Nutzer \"nullUser\" ist nicht in der Datenbank vorhanden", userNotExists.getError());
    }
}