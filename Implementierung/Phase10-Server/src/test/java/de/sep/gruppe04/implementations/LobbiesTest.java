package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.LobbyPlayer;
import de.sep.gruppe04.phase10shared.objects.Result;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

class LobbiesTest {

    private static Lobbies lobbies;
    private static Lobby lobby1;

    private static Lobby lobby2;

    private static MockedStatic<Server> serverMockedStatic;

    @BeforeAll
    public static void setup(){
        serverMockedStatic = mockStatic(Server.class);

        lobbies = new Lobbies();

        lobby1 = new Lobby("lobby1");
        lobby2 = new Lobby("lobby2");

        serverMockedStatic.when(()-> Server.getLobby("lobby1")).thenReturn(lobby1);
        serverMockedStatic.when(()-> Server.getLobby("lobby2")).thenReturn(lobby2);

    }


    @Test
    void joinNonExistingLobby() {

        assertEquals(null, lobbies.join("noLobby", "username").getValue());
        assertEquals(1, lobby1.getPlayer().size());

    }

    @Test
    void joinExistingLobby() {

        assertTrue(lobbies.join("lobby1", "username").isSuccess());
        assertEquals(lobbies.join("lobby1", "username").getValue(), 0);
        assertTrue(lobby1.getPlayer().size() == 1);

    }

    @Test
    void joinFullLobby() {
        lobby1.addPlayer("user0", false, false);
        lobby1.addPlayer("user1", false, false);
        lobby1.addPlayer("user2", false, false);
        lobby1.addPlayer("user3", false, false);
        lobby1.addPlayer("user4", false, false);
        lobby1.addPlayer("user5", false, false);

        assertFalse(lobbies.join("lobby1", "username").isSuccess());
        assertEquals("Lobby ist bereits voll", lobbies.join("lobby1", "username").getError());

    }

    @Test
    void createLobby() {

        assertEquals(new Result<>(lobby1).isSuccess(), lobbies.createLobby("lobby1").isSuccess());
        assertEquals(new Result<>(lobby1).getError(), lobbies.createLobby("lobby1").getError());

    }

    @Test
    void getLobbies() {
        List<Lobby> lobbyList = new ArrayList<>();
        lobbyList.add(lobby1);
        lobbyList.add(lobby2);

        serverMockedStatic.when(() -> Server.getLobbies()).thenReturn(lobbyList);
        Result<Lobby[]> result = lobbies.getLobbies();

        assertTrue(result.isSuccess());
        assertEquals(lobbyList.size(), result.getValue().length);

        for (int i = 0; i < lobbyList.size(); i++) {

            assertEquals(lobbyList.get(i), result.getValue()[i]);

        }


    }
}