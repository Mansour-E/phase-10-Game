package de.sep.gruppe04.phase10client.listeners;

import de.sep.gruppe04.phase10client.game_room.GameRoomController;
import de.sep.gruppe04.phase10shared.objects.GameState;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Phase;
import de.sep.gruppe04.phase10shared.objects.Turn;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class GameRoomListenerTest {
    static GameRoomController testController;
    private static Message testMessage;
    private static GameState testState;

    @BeforeAll
    public static void setup() {
        testController = mock(GameRoomController.class);
        testMessage = new Message("testHost", "testText", "testDate", "testSender");
        testState = new GameState("host", "user", "card", new ArrayList<>(), Turn.DRAW, new ArrayList<>(), new ArrayList<>(), Phase.ONE, 0);
    }

    @Test
    void processMessageGSC() {
        // Given
        QueueMessage<GameState> testMessageGSC = new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.GAME_STATE_CHANGED, testState);

        // When
        GameRoomListener.processMessage(testMessageGSC);

        // Then
        verify(testController).stateChanged(testState);
    }

    @Test
    void processMessageMS() {
        // Given
        QueueMessage<Message> testMessageMS = new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, testMessage);

        // When
        GameRoomListener.processMessage(testMessageMS);

        // Then
        verify(testController).messageReceived(testMessage);
    }

    @Test
    void processMessageGO() {
        // Given
        QueueMessage<String> testMessageGO = new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.GAME_OVER, "host");

        // When
        GameRoomListener.processMessage(testMessageGO);

        // Then
        verify(testController).gameOver("host");
    }
}