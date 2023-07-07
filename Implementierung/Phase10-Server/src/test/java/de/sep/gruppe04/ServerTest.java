package de.sep.gruppe04;

import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.LobbyPlayer;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.utils.Logger;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

class ServerTest {
    private static MockedStatic<Logger> loggerMockedStatic;

    @BeforeAll
    public static void setup() {
        loggerMockedStatic = mockStatic(Logger.class);
    }

    @AfterAll
    public static void teardown() {
        loggerMockedStatic.close();
    }

    @BeforeEach
    public void setupEach() {
        Server.resetLobbies();
    }

    @Test
    void addLobby() {
        // Hinzufügen einer Lobby in die Lobbies-Liste

        // Given
        assertEquals(0, Server.getLobbies().size());

        // When
        Server.addLobby(new Lobby("host"));

        // Then
        assertEquals(1, Server.getLobbies().size());
        assertEquals("host", Server.getLobbies().get(0).host);
    }

    @Test
    void removeLobby() {
        // Entfernen einer vorhandenen Lobby -> Result.isSuccess() == true

        // Given
        assertEquals(0, Server.getLobbies().size());
        Server.addLobby(new Lobby("host"));

        // When
        Result<Integer> removeLobbyResult = Server.removeLobby("host");

        // Then
        assertTrue(removeLobbyResult.isSuccess());
        assertEquals(0, Server.getLobbies().size());
    }

    @Test
    void removeLobbyNoLobby() {
        // Entfernen einer nicht existenten Lobby -> Result.isSuccess() == false

        // Given
        assertEquals(0, Server.getLobbies().size());
        Server.addLobby(new Lobby("host"));

        // When
        Result<Integer> removeLobbyResult = Server.removeLobby("otherHost");

        // Then
        assertFalse(removeLobbyResult.isSuccess());
        assertEquals("Lobby konnte nicht gefunden werden", removeLobbyResult.getError());
        assertEquals(1, Server.getLobbies().size());
    }

    @Test
    void addPlayer() {
        // Hinzufügen eines Spielers in eine vorhandene Lobby -> Result.isSuccess() == true

        // Given
        assertEquals(0, Server.getLobbies().size());
        Server.addLobby(new Lobby("host"));

        // When
        Result<Integer> addPlayerResult = Server.addPlayer("host", new LobbyPlayer("username", false, false));

        // Then
        assertTrue(addPlayerResult.isSuccess());
        assertEquals(2, Server.getLobbies().get(0).getPlayer().size());
        assertEquals("username", Server.getLobbies().get(0).getPlayer().get(1).username());
    }

    @Test
    void addPlayerNoLobby() {
        // Hinzufügen eines Spielers in eine nicht existente Lobby -> Result.isSuccess() == false

        // Given
        assertEquals(0, Server.getLobbies().size());
        Server.addLobby(new Lobby("host"));

        // When
        Result<Integer> addPlayerResult = Server.addPlayer("otherHost", new LobbyPlayer("username", false, false));

        // Then
        assertFalse(addPlayerResult.isSuccess());
        assertEquals("Lobby konnte nicht gefunden werden", addPlayerResult.getError());
        assertEquals(1, Server.getLobbies().size());
    }

    @Test
    void removePlayer() {
        // Entfernen eines Spielers aus einer vorhandenen Lobby -> Result.isSuccess() == true

        // Given
        assertEquals(0, Server.getLobbies().size());
        Server.addLobby(new Lobby("host"));
        Server.addPlayer("host", new LobbyPlayer("username", false, false));

        // When
        Result<Integer> removePlayerResult = Server.removePlayer("host", "username");

        // Then
        assertTrue(removePlayerResult.isSuccess());
        assertEquals(1, Server.getLobbies().get(0).getPlayer().size());
        assertEquals("host", Server.getLobbies().get(0).getPlayer().get(0).username());
    }

    @Test
    void removePlayerNoLobby() {
        // Entfernen eines Spielers aus einer nicht existenten Lobby -> Result.isSuccess() == false

        // Given
        assertEquals(0, Server.getLobbies().size());
        Server.addLobby(new Lobby("host"));

        // When
        Result<Integer> removePlayerResult = Server.removePlayer("otherHost", "username");

        // Then
        assertFalse(removePlayerResult.isSuccess());
        assertEquals("Lobby konnte nicht gefunden werden", removePlayerResult.getError());
        assertEquals(1, Server.getLobbies().size());
    }

    @Test
    void getLobbies() {
        // Testet, ob die Liste richtig ausgegeben wird

        // Given
        assertEquals(0, Server.getLobbies().size());
        Server.addLobby(new Lobby("host"));
        Server.addLobby(new Lobby("otherHost"));

        // When
        List<Lobby> lobbies = Server.getLobbies();

        // Then
        assertEquals(2, lobbies.size());
        assertEquals("host", lobbies.get(0).host);
        assertEquals("otherHost", lobbies.get(1).host);
    }

    @Test
    void getLobby() {
        // Lobby eines Hosts wird ausgegeben

        // Given
        assertEquals(0, Server.getLobbies().size());
        Server.addLobby(new Lobby("host"));

        // When
        Lobby lobby = Server.getLobby("host");

        // Then
        assertNotNull(lobby);
        assertEquals("host", lobby.host);
    }

    @Test
    void getLobbyNoLobby() {
        // Host hat keine Lobby -> lobby ist null

        // Given
        assertEquals(0, Server.getLobbies().size());
        Server.addLobby(new Lobby("host"));

        // When
        Lobby lobby = Server.getLobby("otherHost");

        // Then
        assertNull(lobby);
    }

    @Test
    void resetLobbies() {
        // Setzt die Lobby-Liste zurück

        // Given
        assertEquals(0, Server.getLobbies().size());
        Server.addLobby(new Lobby("host"));

        // When
        Server.resetLobbies();

        // Then
        assertEquals(0, Server.getLobbies().size());
    }
}
