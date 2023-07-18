package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.objects.Card;
import de.sep.gruppe04.objects.ServerGameRoom;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import de.sep.gruppe04.utils.Logger;
import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameRoomTest {
    private static GameRoom gameRoom;

    private static MockedStatic<Queue> mockedQueue;
    private static MockedStatic<Server> mockedServer;
    private static MockedStatic<Logger> loggerMockedStatic;

    @BeforeAll
    static void setup() {
        gameRoom = new GameRoom();
        loggerMockedStatic = mockStatic(Logger.class);
    }

    @AfterAll
    public static void teardown() {
        loggerMockedStatic.close();
    }

    @BeforeEach
    public void setupEach() {
        mockedQueue = mockStatic(Queue.class);
        mockedServer = mockStatic(Server.class);
    }

    @AfterEach
    public void teardownEach() {
        mockedQueue.close();
        mockedServer.close();
    }

    @Test
    void drawCard() {
        // GameRoom ist verfügbar -> Result.isSuccess() == true

        // Given
        ServerGameRoom mockedServerGameRoom = mock(ServerGameRoom.class);
        mockedServer.when(() -> Server.getGameRoom("host")).thenReturn(mockedServerGameRoom);
        when(mockedServerGameRoom.drawCard("username", true)).thenReturn(new Result<>(0));

        // When
        Result<Integer> drawResult = gameRoom.drawCard("host", "username", true);

        // Then
        assertTrue(drawResult.isSuccess());
    }

    @Test
    void drawCardNoGameRoom() {
        // GameRoom ist nicht verfügbar -> Result.isSuccess() == false

        // Given
        mockedServer.when(() -> Server.getGameRoom("host")).thenReturn(null);

        // When
        Result<Integer> drawResult = gameRoom.drawCard("host", "username", true);

        // Then
        assertFalse(drawResult.isSuccess());
        assertEquals("GameRoom nicht gefunden", drawResult.getError());
    }

    @Test
    void playPhase() {
        // GameRoom ist verfügbar -> Result.isSuccess() == true

        // Given
        ServerGameRoom mockedServerGameRoom = mock(ServerGameRoom.class);
        mockedServer.when(() -> Server.getGameRoom("host")).thenReturn(mockedServerGameRoom);
        when(mockedServerGameRoom.playPhase(eq("username"), any())).thenReturn(new Result<>(0));

        // When
        Result<Integer> playResult = gameRoom.playPhase("host", "username", List.of(new ArrayList<>(), new ArrayList<>()));

        // Then
        assertTrue(playResult.isSuccess());
    }

    @Test
    void playPhaseNoGameRoom() {
        // GameRoom ist nicht verfügbar -> Result.isSuccess() == false

        // Given
        mockedServer.when(() -> Server.getGameRoom("host")).thenReturn(null);

        // When
        Result<Integer> playResult = gameRoom.playPhase("host", "username", List.of(new ArrayList<>(), new ArrayList<>()));

        // Then
        assertFalse(playResult.isSuccess());
        assertEquals("GameRoom nicht gefunden", playResult.getError());
    }

    @Test
    void dockCard() {
        // GameRoom ist verfügbar -> Result.isSuccess() == true

        // Given
        ServerGameRoom mockedServerGameRoom = mock(ServerGameRoom.class);
        mockedServer.when(() -> Server.getGameRoom("host")).thenReturn(mockedServerGameRoom);
        when(mockedServerGameRoom.dockCard(eq("username"), any(Card.class), eq("otherUsername"), anyBoolean(), anyBoolean())).thenReturn(new Result<>(0));

        // When
        Result<Integer> dockResult = gameRoom.dockCard("host", "username", "joker.png", "otherUsername", true, true);

        // Then
        assertTrue(dockResult.isSuccess());
    }

    @Test
    void dockCardNoGameRoom() {
        // GameRoom ist nicht verfügbar -> Result.isSuccess() == false

        // Given
        mockedServer.when(() -> Server.getGameRoom("host")).thenReturn(null);

        // When
        Result<Integer> dockResult = gameRoom.dockCard("host", "username", "joker.png", "otherUsername", true, true);

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("GameRoom nicht gefunden", dockResult.getError());
    }

    @Test
    void discardCard() {
        // GameRoom ist verfügbar -> Result.isSuccess() == true

        // Given
        ServerGameRoom mockedServerGameRoom = mock(ServerGameRoom.class);
        mockedServer.when(() -> Server.getGameRoom("host")).thenReturn(mockedServerGameRoom);
        when(mockedServerGameRoom.discardCard(eq("username"), any(), eq(""))).thenReturn(new Result<>(0));

        // When
        Result<Integer> discardResult = gameRoom.discardCard("host", "username", "joker.png", "");

        // Then
        assertTrue(discardResult.isSuccess());
    }

    @Test
    void discardCardNoGameRoom() {
        // GameRoom ist nicht verfügbar -> Result.isSuccess() == false

        // Given
        mockedServer.when(() -> Server.getGameRoom("host")).thenReturn(null);

        // When
        Result<Integer> discardResult = gameRoom.discardCard("host", "username", "joker.png", "");

        // Then
        assertFalse(discardResult.isSuccess());
        assertEquals("GameRoom nicht gefunden", discardResult.getError());
    }

    @Test
    void playerLeaves() {
        // GameRoom ist verfügbar -> Result.isSuccess() == true

        // Given
        ServerGameRoom mockedServerGameRoom = mock(ServerGameRoom.class);
        mockedServer.when(() -> Server.getGameRoom("host")).thenReturn(mockedServerGameRoom);

        // When
        Result<Integer> leaveResult = gameRoom.leave("host", "username");

        // Then
        assertTrue(leaveResult.isSuccess());
    }

    @Test
    void playerLeavesNoGameRoom() {
        // GameRoom ist nicht verfügbar -> Result.isSuccess() == false

        // Given
        mockedServer.when(() -> Server.getGameRoom("host")).thenReturn(null);

        // When
        Result<Integer> leaveResult = gameRoom.leave("host", "username");

        // Then
        assertFalse(leaveResult.isSuccess());
        assertEquals("GameRoom nicht gefunden", leaveResult.getError());
    }

    @Test
    void sendMessage() {
        // Nutzer sendet Nachricht an Lobby -> Queue hat Nachricht erhalten

        // Given
        Message message = new Message("host", "I am so good at this game", "12.12.12, 13:37", "username");

        //When
        gameRoom.sendMessage(message);

        // Then
        mockedQueue.verify(() -> Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, message)), times(1));
    }
}