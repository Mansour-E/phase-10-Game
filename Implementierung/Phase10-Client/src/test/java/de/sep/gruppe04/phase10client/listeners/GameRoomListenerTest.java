package de.sep.gruppe04.phase10client.listeners;

import de.sep.gruppe04.phase10client.game_room.GameRoomController;
import de.sep.gruppe04.phase10shared.objects.GameState;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Phase;
import de.sep.gruppe04.phase10shared.objects.Turn;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static de.sep.gruppe04.phase10shared.objects.queue.GameRoomListenerType.*;
import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.GAME_ROOM;
import static org.mockito.Mockito.*;

class GameRoomListenerTest {
    static GameRoomController testController;
    private static Message testMessage;
    private static GameState testState;

    @BeforeAll
    public static void setup() {
        testController = mock(GameRoomController.class);
        testMessage = new Message("testHost", "testText", "testDate", "testSender");
        testState = new GameState("host", "user", "card", new ArrayList<>(), Turn.DRAW, new ArrayList<>(), new ArrayList<>(), Phase.ONE, 0);

        GameRoomListener.setController(testController);
    }

    @Test
    void processMessageGSC() {
        // Given
        QueueMessage<GameState> testMessageGSC = new QueueMessage<>(GAME_ROOM, GAME_STATE_CHANGED, testState);

        // When
        GameRoomListener.processMessage(testMessageGSC);

        // Then
        verify(testController).stateChanged(testState);
    }

    @Test
    void processMessageMS() {
        // Given
        QueueMessage<Message> testMessageMS = new QueueMessage<>(GAME_ROOM, MESSAGE_SENT, testMessage);

        // When
        GameRoomListener.processMessage(testMessageMS);

        // Then
        verify(testController).messageReceived(testMessage);
    }

    @Test
    void processMessageGO() {
        // Given
        QueueMessage<String> testMessageGO = new QueueMessage<>(GAME_ROOM, GAME_OVER, "host");

        // When
        GameRoomListener.processMessage(testMessageGO);

        // Then
        verify(testController).gameOver("host");
    }

    @Test
    void noController() {
        // Given
        GameRoomListener.setController(null);
        QueueMessage<GameState> testMessageGSC = new QueueMessage<>(GAME_ROOM, GAME_STATE_CHANGED, testState);

        // When
        GameRoomListener.processMessage(testMessageGSC);

        // Then
        verify(testController, times(1)).stateChanged(testState);
    }
}