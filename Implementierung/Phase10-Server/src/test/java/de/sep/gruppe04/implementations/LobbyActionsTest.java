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

import static org.junit.jupiter.api.Assertions.assertTrue;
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


        }

        serverMockedStatic.when(() -> Server.addPlayer("noUserLobby", new LobbyPlayer("Botholomew Bottomness", true, true))).thenReturn(new Result<>("Lobby konnte nicht gefunden werden"));

    }


    @Test
    void addBot() {
        System.out.println(lobbyActions.addBot(true, "Harry"));
        //assertTrue(lobbyActions.addBot(true, botNames[random.nextInt(botNames.length)]).isSuccess());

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

        lobbyActions.sendMessage(message);

        verify(queueMocked, times(1)).addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.MESSAGE_SENT, message));

        
    }
}