package de.sep.gruppe04.database;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.utils.Hashing;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DBPlayerManagerTest {
    private static MockedStatic<Hashing> hashingMockedStatic;
    JDBCPlayerDAO jdbcPlayerDAO = mock(JDBCPlayerDAO.class);

    @BeforeAll
    static void setup(){

        hashingMockedStatic = mockStatic(Hashing.class);
        hashingMockedStatic.when(() -> Hashing.hashPassword("password")).thenReturn("password");

    }

    @Test
    void verifyPassword() {

        //given
        String username = "username";
        String password = "password";
        String usernameFalse = "usernameFalse";
        String passwordFalse = "passwordFalse";
        DBPlayer dbPlayer = new DBPlayer(username, password, 100, 100, 10000);
        when(jdbcPlayerDAO.select(username)).thenReturn(dbPlayer);

        //when
        /*Boolean userAndPasswordVerified = DBPlayerManager.verifyPassword(username, password);
        Boolean userFalsePasswordVerified = DBPlayerManager.verifyPassword(usernameFalse, password);
        Boolean userVerifiedPasswordFalse = DBPlayerManager.verifyPassword(username, passwordFalse);
        Boolean userAndPasswordNotVerified = DBPlayerManager.verifyPassword(username, password);*/


        //then
        /*assertTrue(userAndPasswordVerified);
        assertFalse(userFalsePasswordVerified);
        assertFalse(userVerifiedPasswordFalse);
        assertFalse(userAndPasswordNotVerified);*/





    }

    @Test
    void registerNewUser() {
    }

    @Test
    void deleteUser() {
    }

    @Test
    void getStats() {
    }
}