package de.sep.gruppe04.database;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.utils.Hashing;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DBPlayerManagerTest {
    private static MockedStatic<Hashing> hashingMockedStatic;
    static  DBPlayerManager manager;

    @BeforeAll
    static void setup(){

        JDBCPlayerDAO jdbcPlayerDAO = mock(JDBCPlayerDAO.class);

        manager = new DBPlayerManager(jdbcPlayerDAO);
        hashingMockedStatic = mockStatic(Hashing.class);
        hashingMockedStatic.when(() -> Hashing.hashPassword("password")).thenReturn("password");
        hashingMockedStatic.when(() -> Hashing.verifyPassword("password", "password")).thenReturn(true);

        DBPlayer dbPlayer = new DBPlayer("username", "password", 100, 100, 10000);
        DBPlayer dBPlayerInsert = new DBPlayer("newUsername", "newPassword", 1, 1,1);

        when(jdbcPlayerDAO.select("username")).thenReturn(dbPlayer);
        when(jdbcPlayerDAO.select("newUsername")).thenReturn(null, dBPlayerInsert);
        when(jdbcPlayerDAO.select("nullUser")).thenReturn(null);

        System.out.print(dbPlayer);

    }

    @Test
    void verifyPassword() {

        //testet verifyPassword fuer vorhandenen und nicht vorhandenen User

        //given
        String username = "username";
        String password = "password";
        String usernameFalse = "usernameFalse";
        String passwordFalse = "passwordFalse";



        //when
        Boolean userAndPasswordVerified = manager.verifyPassword(username, password);
        Boolean userFalsePasswordVerified = manager.verifyPassword(usernameFalse, password);
        Boolean userVerifiedPasswordFalse = manager.verifyPassword(username, passwordFalse);
        Boolean userAndPasswordNotVerified = manager.verifyPassword(usernameFalse, passwordFalse);


        //then
        assertTrue(userAndPasswordVerified);
        assertFalse(userFalsePasswordVerified);
        assertFalse(userVerifiedPasswordFalse);
        assertFalse(userAndPasswordNotVerified);

    }

    @Test
    void registerNewUser() {
        //

        //given
        String username = "username";
        String password = "password";
        String newUsername = "newUsername";
        String newPassword = "newPassword";
        String nullUser = "nullUser";


        //when
        Result<Integer> userAlreadyRegistered = manager.registerNewUser(username, password);
        Result<Integer> userRegistered = manager.registerNewUser(newUsername, newPassword);
        Result<Integer> userNotRegistered = manager.registerNewUser(nullUser, password);


        //then
        assertEquals("Dieser Nutzername ist bereits vergeben", userAlreadyRegistered.getError());
        assertEquals("Es ist ein Fehler beim Erstellen aufgetreten. Bitte versuchen Sie es später noch einmal", userNotRegistered.getError());
        assertTrue(userRegistered.isSuccess());
    }

    @Test
    void deleteUser() {
    }

    @Test
    void getStats() {
    }
}