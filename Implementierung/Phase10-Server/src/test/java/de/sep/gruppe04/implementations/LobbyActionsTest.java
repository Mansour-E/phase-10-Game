package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.LobbyPlayer;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;

import java.lang.reflect.Array;
import java.util.List;
import java.util.Random;
import java.util.function.BooleanSupplier;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LobbyActionsTest {
    private static Lobby lobby;

    private static  LobbyActions lobbyActions;

    private static MockedStatic<Server> serverMockedStatic;

    private static Queue queueMocked;

    private static String[] botNames;

    private static Random random;

    private static Message message;

    @BeforeEach
    public void setup(){

        lobby = new Lobby("userLobby");

        lobbyActions = new LobbyActions();

        botNames = lobbyActions.getBotNames();

        random = lobbyActions.getRandom();

        message = new Message("hostname", "I am so good at this game", "12.12.12, 13:37", "username");
        
        serverMockedStatic = mockStatic(Server.class);

        queueMocked = mock(Queue.class);
        

        for (int i = 0; i < botNames.length; i++) {

            int finalI = i;
            serverMockedStatic.when(() -> Server.addPlayer("userLobby", new LobbyPlayer(botNames[finalI], true, true))).thenReturn(new Result<>(0));
            serverMockedStatic.when(() -> Server.addPlayer("noUserLobby", new LobbyPlayer(botNames[finalI], true, true))).thenReturn(new Result<>("Lobby konnte nicht gefunden werden"));

        }

        serverMockedStatic.when(() -> Server.removePlayer("noUserLobby", "playerName")).thenReturn(new Result<>(0));
        serverMockedStatic.when(() -> Server.removeLobby("userLobby")).thenReturn(new Result<>(0));
    }


    @Test
    void addBot() {

        //testet addBot() erfolgreich ausgefuehrt wurde
        System.out.println(botNames[random.nextInt(botNames.length)]);
        assertTrue(lobbyActions.addBot(true, "userLobby").isSuccess());
        //
        assertEquals(new Result<>("Lobby konnte nicht gefunden werden").getError(), lobbyActions.addBot(true, "noUserLobby").getError());
    }

    @Test
    void kick() {

        assertTrue(lobbyActions.kick("playerName", false, false, "noUserLobby").isSuccess());

    }

    @Test
    void startGame() {
    }

    @Test
    void leaveHost() {

        assertTrue(lobbyActions.leave("userLobby", "userLobby", true).isSuccess());
    }

    @Test
    void leavePlayer() {

        assertTrue(lobbyActions.leave("playerName", "noUserLobby", false).isSuccess());
    }

    @Test
    void sendMessage() {

        lobbyActions.sendMessage(message);

        verify(queueMocked, times(1)).addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.MESSAGE_SENT, message));

        
    }
}