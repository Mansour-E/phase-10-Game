package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;

import static de.sep.gruppe04.implementations.Queue.getQueueData;
import static de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType.*;
import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.*;
import static de.sep.gruppe04.phase10shared.objects.queue.GameRoomListenerType.*;
import static org.junit.jupiter.api.Assertions.*;

class QueueTest {
    private static Queue queue;

    @BeforeAll
    static void setup(){
        queue = new Queue();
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
        QueueMessage<?>[] receivedMessagesFirst =  queue.listen(username);
        QueueMessage<?>[] receivedMessagesSecond = queue.listen(username);

        // Then
        assertEquals(queueMessage, receivedMessagesFirst);
        assertEquals(0, receivedMessagesSecond.length);

    }

    @Test
    void destroy() {
        // test to destroy the queue of user username

        //given
        String username = "username";
        HashMap<String, QueueMessage<?>[]> retrievedQueueData = getQueueData();
        QueueMessage<?>[] queueMessage = new QueueMessage<?>[]{new QueueMessage<>(LOBBIES, PLAYER_JOINED, 0)};

        retrievedQueueData.put(username, queueMessage);

        //when
        queue.destroy(username);

        assertFalse(retrievedQueueData.containsKey(username));
    }

    @Test
    void addMessage() {

        //testet, ob eine QueueMessage in queueData eingefuegt werden kann

        //given
        String username1 = "username1";
        String username2 = "username2";

        QueueMessage<?>[] queueMessage1 = new QueueMessage<?>[]{new QueueMessage<>(LOBBIES, PLAYER_JOINED, 0)};
        QueueMessage<?>[] queueMessage2 = new QueueMessage<?>[]{new QueueMessage<>(LOBBY, PLAYER_LEFT, 1)};
        QueueMessage<?> newmessage = new QueueMessage<>(GAME_ROOM, GAME_STATE_CHANGED, 0);
        HashMap<String, QueueMessage<?>[]> retrievedQueueData = getQueueData();

        retrievedQueueData.put(username1, queueMessage1);
        retrievedQueueData.put(username2, queueMessage2);


        //when
        queue.addMessage(newmessage);

        //then
        System.out.println(Arrays.toString(retrievedQueueData.get(username1)));
        assertEquals(newmessage, retrievedQueueData.get(username1)[1]);
        assertEquals(newmessage, retrievedQueueData.get(username2)[1]);


    }
}