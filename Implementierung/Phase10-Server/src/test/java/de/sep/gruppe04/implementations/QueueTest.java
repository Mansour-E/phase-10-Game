package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.objects.GameState;
import de.sep.gruppe04.phase10shared.objects.Phase;
import de.sep.gruppe04.phase10shared.objects.Turn;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.utils.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.util.ArrayList;
import java.util.HashMap;

import static de.sep.gruppe04.implementations.Queue.getQueueData;
import static de.sep.gruppe04.phase10shared.objects.queue.GameRoomListenerType.GAME_OVER;
import static de.sep.gruppe04.phase10shared.objects.queue.GameRoomListenerType.GAME_STATE_CHANGED;
import static de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType.PLAYER_JOINED;
import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

class QueueTest {
    private static Queue queue;

    private static MockedStatic<Logger> mockedLogger;

    @BeforeAll
    static void setup() {
        queue = new Queue();
    }

    @BeforeEach
    void setupEach() {
        mockedLogger = mockStatic(Logger.class);
    }

    @AfterEach
    void teardownEach() {
        mockedLogger.close();
    }

    @Test
    void create() {
        // Für einen Nutzer wird eine Queue erstellt

        // Given
        String username = "username";

        // When
        queue.create(username);

        // Then
        assertTrue(getQueueData().containsKey(username));
    }

    @Test
    void listen() {
        // 1. gibt aus Queue alle Messages für key user
        // 2. gibt message[0] weil keine neuen messages

        // Given
        String username = "username";
        HashMap<String, QueueMessage<?>[]> retrievedQueueData = getQueueData();
        QueueMessage<?>[] queueMessage = new QueueMessage<?>[]{new QueueMessage<>(LOBBIES, PLAYER_JOINED, 0)};

        // Einfügen von queueObjekten zum Testen
        retrievedQueueData.put(username, queueMessage);

        // When
        QueueMessage<?>[] receivedMessagesFirst = queue.listen(username);
        QueueMessage<?>[] receivedMessagesSecond = queue.listen(username);

        // Then
        assertEquals(queueMessage, receivedMessagesFirst);
        assertEquals(0, receivedMessagesSecond.length);
    }

    @Test
    void listenNoUser() {
        // Wenn der Nutzer keine Queue hat, erhält er immer ein leeres Nachrichten-Array

        // Given
        HashMap<String, QueueMessage<?>[]> retrievedQueueData = getQueueData();
        QueueMessage<?>[] queueMessage = new QueueMessage<?>[]{new QueueMessage<>(LOBBIES, PLAYER_JOINED, 0)};
        retrievedQueueData.put("username", queueMessage);

        // When
        QueueMessage<?>[] receivedMessages = queue.listen("noUsername");

        // Then
        assertEquals(0, receivedMessages.length);
    }

    @Test
    void destroy() {
        // Queue wird zerstört

        // Given
        String username = "username";
        HashMap<String, QueueMessage<?>[]> retrievedQueueData = getQueueData();
        QueueMessage<?>[] queueMessage = new QueueMessage<?>[]{new QueueMessage<>(LOBBIES, PLAYER_JOINED, 0)};

        retrievedQueueData.put(username, queueMessage);

        // When
        queue.destroy(username);

        // Then
        assertFalse(retrievedQueueData.containsKey(username));
    }

    @Test
    void addMessage() {
        // Testet, ob eine QueueMessage in queueData eingefügt werden kann

        // Given
        String username1 = "username1";
        String username2 = "username2";

        QueueMessage<?>[] queueMessage1 = new QueueMessage<?>[]{new QueueMessage<>(LOBBIES, PLAYER_JOINED, 0)};
        QueueMessage<?>[] queueMessage2 = new QueueMessage<?>[]{new QueueMessage<>(LOBBY, LobbyListenerType.PLAYER_LEFT, 1)};
        QueueMessage<?> newMessage = new QueueMessage<>(GAME_ROOM, GAME_OVER, 0);
        HashMap<String, QueueMessage<?>[]> retrievedQueueData = getQueueData();

        retrievedQueueData.put(username1, queueMessage1);
        retrievedQueueData.put(username2, queueMessage2);


        // When
        Queue.addMessage(newMessage);

        // Then
        assertEquals(newMessage, retrievedQueueData.get(username1)[1]);
        assertEquals(newMessage, retrievedQueueData.get(username2)[1]);
    }

    @Test
    void addMessageWithGameState() {
        // Testet, ob eine QueueMessage in queueData eingefügt werden kann, wenn es sich um eine Änderung eines GameStates handelt

        // Given
        String username1 = "username1";
        String username2 = "username2";

        GameState state1 = new GameState("host", "username1", "number/red/one", new ArrayList<>(), Turn.DRAW, new ArrayList<>(), new ArrayList<>(), Phase.ONE, 0);
        GameState state2 = new GameState("host", "username2", "number/red/one", new ArrayList<>(), Turn.WAIT_FOR_TURN, new ArrayList<>(), new ArrayList<>(), Phase.ONE, 0);
        GameState state3 = new GameState("host", "username1", "number/red/two", new ArrayList<>(), Turn.AFTER_DRAW, new ArrayList<>(), new ArrayList<>(), Phase.ONE, 0);
        GameState state4 = new GameState("host", "username2", "number/red/two", new ArrayList<>(), Turn.WAIT_FOR_TURN, new ArrayList<>(), new ArrayList<>(), Phase.ONE, 0);

        QueueMessage<?>[] queueMessage1 = new QueueMessage<?>[]{new QueueMessage<>(GAME_ROOM, GAME_STATE_CHANGED, state1)};
        QueueMessage<?>[] queueMessage2 = new QueueMessage<?>[]{new QueueMessage<>(GAME_ROOM, GAME_STATE_CHANGED, state2)};
        QueueMessage<?> newMessage1 = new QueueMessage<>(GAME_ROOM, GAME_STATE_CHANGED, state3);
        QueueMessage<?> newMessage2 = new QueueMessage<>(GAME_ROOM, GAME_STATE_CHANGED, state4);
        HashMap<String, QueueMessage<?>[]> retrievedQueueData = getQueueData();

        retrievedQueueData.put(username1, queueMessage1);
        retrievedQueueData.put(username2, queueMessage2);


        // When
        Queue.addMessage(newMessage1);
        Queue.addMessage(newMessage2);

        // Then
        assertEquals(newMessage1, retrievedQueueData.get(username1)[1]);
        assertEquals(newMessage2, retrievedQueueData.get(username2)[1]);
    }
}