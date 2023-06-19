package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.mockito.Mockito.mockStatic;

class LobbyActionsTest {

    private static  LobbyActions lobbyActions;

    private static MockedStatic<Server> serverMockedStatic;

    @BeforeEach
    public void setup(){

        LobbyActions lobbyActions = new LobbyActions();

        serverMockedStatic = mockStatic(Server.class);

        //serverMockedStatic.when(() -> Server.addPlayer()

    }


    @Test
    void addBot() {
    }

    @Test
    void kick() {
    }

    @Test
    void startGame() {
    }

    @Test
    void leave() {
    }

    @Test
    void sendMessage() {
    }
}