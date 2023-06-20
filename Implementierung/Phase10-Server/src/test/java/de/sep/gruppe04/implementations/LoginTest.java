package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.database.DBPlayerManager;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.utils.Hashing;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

class LoginTest {
    private static  Login login;
    private static MockedStatic<DBPlayerManager> dbPlayerManagerMockedStatic;

    private static MockedStatic<Hashing> hashingMockedStatic;

    @BeforeEach
    public void setup(){

        dbPlayerManagerMockedStatic = mockStatic(DBPlayerManager.class);

        hashingMockedStatic = mockStatic(Hashing.class);

         login = new Login();

        //richtiges Passwort und Username
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.verifyPassword("username", "password")).thenReturn(true);
        //falsches Passwort und richtiger USername
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.verifyPassword("username", "noPassword")).thenReturn(false);
        //richtige Passwort falscher Username
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.verifyPassword("noUsername", "Password")).thenReturn(false);
        //falsches Passwort falscher Username
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.verifyPassword("noUsername", "noPassword")).thenReturn(false);

        //gemocktes Hashing
        hashingMockedStatic.when(() -> Hashing.hashPassword("password")).thenReturn("hashPassword");

        //neuerUsername und Passwort registiert
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.registerNewUser("newUsername", "hashPassword")).thenReturn(new Result<Integer>(0));
        //usedUsername und Passwort nicht registiert
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.registerNewUser("usedUsername", "hashPassword")).thenReturn(new Result<>("Dieser Nutzername ist bereits vergeben"));
        //brokenUsername und Passwort nicht registiert
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.registerNewUser("brokenUsername", "hashPassword")).thenReturn(new Result<>("Dieser Nutzername ist bereits vergeben"));


    }

    @Test
    void loginCorrect() {
        //testet ob mit richtigen Password und Username Result = success

        assertTrue(login.login("username", "password").isSuccess());
        //testet ob Result value == 0
        assertEquals(0, login.login("username", "password").getValue());
    }
    @Test
    void loginNoPassword() {
        System.out.println(login);
        //testet ob mit falschen Password und Username Result != success
        assertFalse(login.login("username", "noPassword").isSuccess());
        //testet ob Result value == 0
        assertEquals(new Result<>("Der Nutzername oder das Passwort sind falsch").getError(), login.login("username", "noPassword").getError());
    }

    @Test
    void loginNoUserName() {
        System.out.println(login);
        //testet ob mit richtigen Password und  falschen Username Result != success
        assertFalse(login.login("noUsername", "password").isSuccess());
        //testet ob Result error passt
        assertEquals(new Result<>("Der Nutzername oder das Passwort sind falsch").getError(), login.login("noUsername", "password").getError());
    }

    @Test
    void loginNoUserNameNoPassword() {
        System.out.println(login);
        //testet ob mit falschen Password und  falschen Username Result != success
        assertFalse(login.login("noUsername", "noPassword").isSuccess());
        //testet ob Result Error passt
        assertEquals(new Result<>("Der Nutzername oder das Passwort sind falsch").getError(), login.login("noUsername", "noPassword").getError());
    }

    @Test
    void registerNewUser() {

        //testet ob registerfunktion erfolgreiches result liefert
        assertFalse(login.registerUser("brokenUsername", "password").isSuccess());
        //testet ob richtiges result geliefert wird
        assertEquals(new Result<>(0).getValue(), login.registerUser("newUsername", "password").getValue());

    }

    @Test
    void registerOldUser() {

        //testet ob registerfunktion erfolgreiches result liefert
        assertFalse(login.registerUser("oldUsername", "password").isSuccess());
        //testet ob richtiges result geliefert wird
        assertEquals(new Result<>("Dieser Nutzername ist bereits vergeben").getError(), login.registerUser("oldUsername", "password").getError());

    }

    @Test
    void registerBrokenUser() {

        //testet ob registerfunktion erfolgreiches result liefert
        assertFalse(login.registerUser("brokenUsername", "password").isSuccess());
        //testet ob richtiges result geliefert wird
        assertEquals(new Result<>("Dieser Nutzername ist bereits vergeben").getError(), login.registerUser("oldUsername", "password").getError());

    }
}