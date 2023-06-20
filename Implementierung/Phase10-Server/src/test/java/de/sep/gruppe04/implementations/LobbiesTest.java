package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.utils.Logger;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

class LobbiesTest {

    private static Lobbies lobbies;

    private static MockedStatic<Server> serverMockedStatic;
    private static MockedStatic<Logger> loggerMockedStatic;

    @BeforeAll
    public static void setup() {
        lobbies = new Lobbies();

        serverMockedStatic = mockStatic(Server.class);
        loggerMockedStatic = mockStatic(Logger.class);
    }

    @AfterAll
    public static void teardown() {
        serverMockedStatic.close();
        loggerMockedStatic.close();
    }

    @Test
    void joinNonExistingLobby() {
        // Lobby existiert nicht -> Result.isSuccess == false

        // Given
        serverMockedStatic.when(() -> Server.getLobby("noLobby")).thenReturn(null);

        // When
        Result<Lobby> joinResult = lobbies.join("noLobby", "username");

        // Then
        assertFalse(joinResult.isSuccess());
        assertEquals("Lobby konnte nicht gefunden werden", joinResult.getError());
    }

    @Test
    void joinExistingLobby() {
        // Lobby existiert -> Result.isSuccess == true

        // Given
        Lobby lobby = new Lobby("lobby");
        Lobby lobbyWithPlayer = new Lobby("lobby");
        lobbyWithPlayer.addPlayer("username", false, false);

        serverMockedStatic.when(() -> Server.getLobby("lobby")).thenReturn(lobby, lobbyWithPlayer);

        // When
        Result<Lobby> joinResult = lobbies.join("lobby", "username");

        // Then
        assertTrue(joinResult.isSuccess());
        assertEquals(2, joinResult.getValue().getPlayer().size());
    }

    @Test
    void joinFullLobby() {
        // Lobby ist voll -> Result.isSuccess == false

        // Given
        Lobby lobby = new Lobby("lobby");
        lobby.addPlayer("user0", false, false);
        lobby.addPlayer("user1", false, false);
        lobby.addPlayer("user2", false, false);
        lobby.addPlayer("user3", false, false);
        lobby.addPlayer("user4", false, false);

        serverMockedStatic.when(() -> Server.getLobby("lobby")).thenReturn(lobby);

        // When
        Result<Lobby> joinResult = lobbies.join("lobby", "username");

        // Then
        assertFalse(joinResult.isSuccess());
        assertEquals("Lobby ist bereits voll", joinResult.getError());
    }

    @Test
    void createNewLobby() {
        // Lobby mit Host "lobby" existiert noch nicht -> Result.isSuccess == true

        // Given
        serverMockedStatic.when(() -> Server.getLobby("noLobby")).thenReturn(null);

        // When
        Result<Lobby> createResult = lobbies.createLobby("lobby");

        // Then
        assertTrue(createResult.isSuccess());
        assertEquals("lobby", createResult.getValue().host);
        assertEquals(1, createResult.getValue().getPlayer().size());
    }

    @Test
    void createExistingLobby() {
        // Lobby mit Host "lobby" existiert schon -> Result.isSuccess == false

        // Given
        Lobby lobby = new Lobby("lobby");
        serverMockedStatic.when(() -> Server.getLobby("lobby")).thenReturn(lobby);

        // When
        Result<Lobby> createResult = lobbies.createLobby("lobby");

        // Then
        assertFalse(createResult.isSuccess());
        assertEquals("Es existiert bereits eine Lobby mit diesem Host", createResult.getError());
    }

    @Test
    void getLobbies() {
        // Lobbies sind vorhanden -> Result.isSuccess == false

        // Given
        List<Lobby> lobbyList = new ArrayList<>();
        lobbyList.add(new Lobby("lobby1"));
        lobbyList.add(new Lobby("lobby2"));
        lobbyList.add(new Lobby("lobby3"));

        serverMockedStatic.when(Server::getLobbies).thenReturn(lobbyList);

        // When
        Result<Lobby[]> lobbiesResult = lobbies.getLobbies();

        // Then
        assertTrue(lobbiesResult.isSuccess());
        assertEquals(lobbyList.size(), lobbiesResult.getValue().length);

        for (int i = 0; i < lobbyList.size(); i++) {
            assertEquals(lobbyList.get(i).host, lobbiesResult.getValue()[i].host);
        }
    }
}