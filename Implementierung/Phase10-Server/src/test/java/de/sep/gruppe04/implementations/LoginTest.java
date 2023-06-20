package de.sep.gruppe04.implementations;

import de.sep.gruppe04.database.DBPlayerManager;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.utils.Hashing;
import de.sep.gruppe04.utils.Logger;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

class LoginTest {
    private static Login login;

    private static MockedStatic<DBPlayerManager> dbPlayerManagerMockedStatic;
    private static MockedStatic<Hashing> hashingMockedStatic;
    private static MockedStatic<Logger> loggerMockedStatic;

    @BeforeAll
    public static void setup(){
        login = new Login();

        dbPlayerManagerMockedStatic = mockStatic(DBPlayerManager.class);
        hashingMockedStatic = mockStatic(Hashing.class);
        loggerMockedStatic = mockStatic(Logger.class);


        hashingMockedStatic.when(() -> Hashing.hashPassword("password")).thenReturn("hashPassword");
    }

    @AfterAll
    public static void teardown() {
        dbPlayerManagerMockedStatic.close();
        hashingMockedStatic.close();
        loggerMockedStatic.close();
    }

    @Test
    void loginCorrect() {
        // Richtiger Name und richtiges Passwort -> Result.isSuccess() == true

        // Given
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.verifyPassword("username", "password")).thenReturn(true);

        // When
        Result<Integer> loginResult = login.login("username", "password");

        // Then
        assertTrue(loginResult.isSuccess());
        assertEquals(0, loginResult.getValue());
    }
    @Test
    void loginNoPassword() {
        // Richtiger Name und falsches Passwort -> Result.isSuccess() == false

        // Given
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.verifyPassword("username", "noPassword")).thenReturn(false);

        // When
        Result<Integer> loginResult = login.login("username", "noPassword");

        // Then
        assertFalse(loginResult.isSuccess());
        assertEquals("Der Nutzername oder das Passwort sind falsch", loginResult.getError());
    }

    @Test
    void loginNoUserName() {
        // Falscher Name und richtiges Passwort -> Result.isSuccess() == false

        // Given
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.verifyPassword("noUsername", "Password")).thenReturn(false);

        // When
        Result<Integer> loginResult = login.login("noUsername", "password");

        // Then
        assertFalse(loginResult.isSuccess());
        assertEquals("Der Nutzername oder das Passwort sind falsch", loginResult.getError());
    }

    @Test
    void loginNoUserNameNoPassword() {
        // Falscher Name und falsches Passwort -> Result.isSuccess() == false

        // Given
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.verifyPassword("noUsername", "noPassword")).thenReturn(false);

        // When
        Result<Integer> loginResult = login.login("noUsername", "noPassword");

        // Then
        assertFalse(loginResult.isSuccess());
        assertEquals("Der Nutzername oder das Passwort sind falsch", loginResult.getError());
    }

    @Test
    void registerNewUser() {
        // Neuer Nutzername -> Result.isSuccess() == true

        // Given
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.registerNewUser("newUsername", "hashPassword")).thenReturn(new Result<>(0));

        //When
        Result<Integer> registerResult = login.registerUser("newUsername", "password");

        // Then
        assertTrue(registerResult.isSuccess());
        assertEquals(0, registerResult.getValue());
    }

    @Test
    void registerUsedUser() {
        // Vergebener Nutzername -> Result.isSuccess() == false

        // Given
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.registerNewUser("usedUsername", "hashPassword")).thenReturn(new Result<>("Dieser Nutzername ist bereits vergeben"));

        //When
        Result<Integer> registerResult = login.registerUser("usedUsername", "password");

        // Then
        assertFalse(registerResult.isSuccess());
        assertEquals("Dieser Nutzername ist bereits vergeben", registerResult.getError());
    }

    @Test
    void registerBrokenUser() {
        // Fehler während dem Hinzufügen -> Result.isSuccess() == false

        // Given
        dbPlayerManagerMockedStatic.when(() -> DBPlayerManager.registerNewUser("brokenUsername", "hashPassword")).thenReturn(new Result<>("Dieser Nutzername ist bereits vergeben"));

        //When
        Result<Integer> registerResult = login.registerUser("brokenUsername", "password");

        // Then
        assertFalse(registerResult.isSuccess());
        assertEquals("Dieser Nutzername ist bereits vergeben", registerResult.getError());
    }
}