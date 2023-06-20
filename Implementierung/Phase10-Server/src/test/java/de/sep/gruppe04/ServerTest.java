package de.sep.gruppe04;

import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.LobbyPlayer;
import de.sep.gruppe04.phase10shared.objects.Result;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ServerTest {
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
    void addPlayer() {
        // Hinzufügen eines Spielers in eine vorhandene Lobby -> Result.isSuccess() == true

        // Given
        assertEquals(0, Server.getLobbies().size());
        Server.addLobby(new Lobby("host"));
        assertEquals(1, Server.getLobbies().size());

        // When
        Result<Integer> addPlayerResult = Server.addPlayer("host", new LobbyPlayer("username", false, false));

        // Then
        assertTrue(addPlayerResult.isSuccess());
        assertEquals(1, Server.getLobbies().get(0).getPlayer().size());
        assertEquals("username", Server.getLobbies().get(0).getPlayer().get(1).username());
    }

    @Test
    void addPlayerNoLobby() {
        // Hinzufügen eines Spielers in eine nicht existente Lobby -> Result.isSuccess() == false

        // Given
        assertEquals(0, Server.getLobbies().size());

        // When
        Result<Integer> addPlayerResult = Server.addPlayer("host", new LobbyPlayer("username", false, false));

        // Then
        assertFalse(addPlayerResult.isSuccess());
        assertEquals("Lobby konnte nicht gefunden werden", addPlayerResult.getError());
        assertEquals(0, Server.getLobbies().size());
    }

    @Test
    void removePlayer() {
        // Entfernen eines Spielers aus einer vorhandenen Lobby -> Result.isSuccess() == true

        // Given
        assertEquals(0, Server.getLobbies().size());
        Server.addLobby(new Lobby("host"));
        Server.addPlayer("host", new LobbyPlayer("username", false, false));

        // When
        Result<Integer> addPlayerResult = Server.addPlayer("host", new LobbyPlayer("username", false, false));

        // Then
        assertTrue(addPlayerResult.isSuccess());
        assertEquals(1, Server.getLobbies().get(0).getPlayer().size());
        assertEquals("username", Server.getLobbies().get(0).getPlayer().get(1).username());
    }
}
