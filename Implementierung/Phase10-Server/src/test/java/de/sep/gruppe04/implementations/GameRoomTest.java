package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.times;

class GameRoomTest {
    private static GameRoom gameRoom;

    private static MockedStatic<Queue> queueMockedStatic;

    @BeforeAll
    static void setup(){
        gameRoom  = new GameRoom();
    }

    @BeforeEach
    public void setupEach() {
        queueMockedStatic = mockStatic(Queue.class);
    }

    @AfterEach
    public void teardownEach() {
        queueMockedStatic.close();
    }

    /*
    @Test
    void drawCardAtStartOfTurn() {
        // Ziehen sollte am Start des Zugs immer möglich sein -> Result.isSuccess() == true

        // Given
        // TODO: Spieler befindet sich am Anfang des eigenen Zuges

        // When
        Result<Integer> drawDiscardResult = gameRoom.drawCard("username", true);

        // Then
        assertTrue(drawDiscardResult.isSuccess());

        // When
        Result<Integer> drawNormalResult = gameRoom.drawCard("username", false);

        // Then
        assertTrue(drawNormalResult.isSuccess());
    }

    @Test
    void drawCardNotAtStartOfTurn() {
        // Ziehen ist nur am Start des Zugs möglich -> Result.isSuccess() == false

        // Given
        // TODO: Spieler befindet sich nicht am Anfang des eigenen Zuges

        // When
        Result<Integer> drawDiscardResult = gameRoom.drawCard("username", true);

        // Then
        assertFalse(drawDiscardResult.isSuccess());
        assertEquals("Nur am Anfang des eigenen Zugs erlaubt", drawDiscardResult.getError());

        // When
        Result<Integer> drawNormalResult = gameRoom.drawCard("username", false);

        // Then
        assertFalse(drawNormalResult.isSuccess());
        assertEquals("Nur am Anfang des eigenen Zugs erlaubt", drawDiscardResult.getError());
    }

    @Test
    void playValidPhase() {
        // Nutzer kann Phase nach dem Ziehen spielen, da passende Karten auf der Hand sind -> Result.isSuccess() == true

        // Given
        // TODO: Spieler befindet sich im eigenen Zug
        // TODO: Check, ob die Hand die richtige Phase enthält gibt true aus

        // When
        Result<Integer> playPhaseResult = gameRoom.playPhase("username");

        // Then
        assertTrue(playPhaseResult.isSuccess());
    }

    @Test
    void playInvalidPhase() {
        // Nutzer kann Phase nach dem Ziehen nicht spielen, da passende Karten nicht auf der Hand sind -> Result.isSuccess() == false

        // Given
        // TODO: Spieler befindet sich im eigenen Zug
        // TODO: Check, ob die Hand die richtige Phase enthält gibt false aus

        // When
        Result<Integer> playPhaseResult = gameRoom.playPhase("username");

        // Then
        assertFalse(playPhaseResult.isSuccess());
        assertEquals("Keine passenden karten für die Phase auf der Hand", playPhaseResult.getError());
    }

    @Test
    void playPhaseNotAtCorrectTime() {
        // Nutzer kann Phase nach dem Ziehen nicht spielen, da passende Karten nicht auf der Hand sind -> Result.isSuccess() == false

        // Given
        // TODO: Spieler befindet sich nicht im eigenen Zug

        // When
        Result<Integer> playPhaseResult = gameRoom.playPhase("username");

        // Then
        assertFalse(playPhaseResult.isSuccess());
        assertEquals("Phasen können nur im eigenen Zug, nach dem Ziehen ausgespielt werden", playPhaseResult.getError());
    }

    @Test
    void dockValideCard() {
        // Nutzer kann Karte an andere Phase andocken, da eine andockbare Karte auf der Hand ist und der Nutzer am Zug ist und seine eigene Phase bereits ausgespielt hat -> Result.isSuccess() == true

        // Given
        // TODO: Spieler befindet sich im eigenen Zug
        // TODO: Spieler hat eigene Phase gespielt
        // TODO: Check, ob die Hand eine dockbare Karte enthält ist true

        // When
        Result<Integer> dockResult = gameRoom.dockCard("username", "otherUsername");

        // Then
        assertTrue(dockResult.isSuccess());
    }

    @Test
    void dockInvalideCard() {
        // Nutzer kann keine Karte an andere Phase andocken, da er keine andockbare Karte auf der Hand hat, obwohl der Nutzer am Zug ist und seine eigene Phase bereits ausgespielt hat -> Result.isSuccess() == false

        // Given
        // TODO: Spieler befindet sich im eigenen Zug
        // TODO: Spieler hat eigene Phase gespielt
        // TODO: Check, ob die Hand eine dockbare Karte enthält ist false

        // When
        Result<Integer> dockResult = gameRoom.dockCard("username", "otherUsername");

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Keine andockbare Karte für die Phase von \"otherUsername\" auf der Hand", dockResult.getError());
    }

    @Test
    void dockCardNoPhase() {
        // Nutzer kann keine Karte an andere Phase andocken, obwohl der Nutzer am Zug ist, da seine eigene Phase nicht ausgespielt ist -> Result.isSuccess() == false

        // Given
        // TODO: Spieler befindet sich im eigenen Zug
        // TODO: Spieler hat keine eigene Phase gespielt

        // When
        Result<Integer> dockResult = gameRoom.dockCard("username", "otherUsername");

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Eigene Phase wurde noch nicht ausgespielt", dockResult.getError());
    }

    @Test
    void dockCardNotAtCorrectTime() {
        // Nutzer kann keine Karte an andere Phase andocken, da der Nutzer nicht am Zug ist, oder noch nicht gezogen hat -> Result.isSuccess() == false

        // Given
        // TODO: Spieler befindet sich nicht im eigenen Zug

        // When
        Result<Integer> dockResult = gameRoom.dockCard("username", "otherUsername");

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Karten können nur im eigenen Zug, nach dem Ziehen angedockt werden", dockResult.getError());
    }

    @Test
    void discardCardAfterDraw() {
        // Nutzer kann Karte nach dem Ziehen abwerfen -> Result.isSuccess() == true

        // Given
        // TODO: Spieler befindet sich im eigenen Zug

        // When
        Result<Integer> dockResult = gameRoom.discardCard("username", "number/red/ten");

        // Then
        assertTrue(dockResult.isSuccess());
    }

    @Test
    void discardCardNotAtCorrectTime() {
        // Nutzer kann Karte nicht abwerfen, wenn dieser nicht an der Reihe ist, oder noch nicht gezogen hat -> Result.isSuccess() == false

        // Given
        // TODO: Spieler befindet sich nicht im eigenen Zug

        // When
        Result<Integer> dockResult = gameRoom.discardCard("username", "number/red/ten");

        // Then
        assertTrue(dockResult.isSuccess());
        assertEquals("Karten können nur im eigenen Zug, nach dem Ziehen abgeworfen werden", dockResult.getError());
    }

    @Test
    void sendMessage() {
        // Nutzer sendet Nachricht an Lobby -> Queue hat Nachricht erhalten

        // Given
        Message message = new Message("hostname", "I am so good at this game", "12.12.12, 13:37", "username");;

        //When
        gameRoom.sendMessage(message);

        // Then
        queueMockedStatic.verify(() -> Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, message)), times(1));
    }
    */
}