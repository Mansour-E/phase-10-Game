package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.objects.Message;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static de.sep.gruppe04.implementations.Queue.getQueueData;
import  de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;

import java.util.HashMap;

import static de.sep.gruppe04.phase10shared.objects.queue.LobbiesListenerType.LOBBY_OPENED;
import static de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType.PLAYER_JOINED;
import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.*;
import static org.junit.jupiter.api.Assertions.*;

class QueueTest {

    private static Queue queue;
    @BeforeAll
    static void setup(){
        queue = new Queue();


    }

    @Test
    void create() {
        //ein Nutzer wird in Queue aufgenommen

        //given
        String username = "username";

        //when
        queue.create(username);
        HashMap<String, QueueMessage<?>[]> retrievedQueueData = queue.getQueueData(); //warum added er das in die queue Hashmap?

        //then
        assertEquals(true, queue.getQueueData().containsKey(username));

        //assertEquals(null, retrievedQueueData.get(username));

    }

    @Test
    void listen() {
        //1. gibt aus queue alle messages fuer key user
        // 2. gibt message[0] weil keine neuen messages

        //given
        String username = "username";
        HashMap<String, QueueMessage<?>[]> retrievedQueueData = queue.getQueueData();
        QueueMessage[] queueMessage = new QueueMessage[]{new QueueMessage(LOBBIES, PLAYER_JOINED, 0)};

        //einfuegen von queueObjekten zum Testen
        retrievedQueueData.put(username, queueMessage);

        //when

        QueueMessage[] receivedMessagesFirst =  queue.listen(username);
        QueueMessage[] receivedMessagesSecond = queue.listen(username);

        //then
        assertEquals(queueMessage, receivedMessagesFirst);
        assertEquals(0, receivedMessagesSecond.length);

    }

    @Test
    void destroy() {

    }

    @Test
    void addMessage() {
    }
}