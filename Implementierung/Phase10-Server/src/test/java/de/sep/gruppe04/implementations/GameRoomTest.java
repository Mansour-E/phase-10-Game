package de.sep.gruppe04.implementations;

import de.sep.gruppe04.objects.*;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;
import org.junit.BeforeClass;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import javax.net.ssl.HostnameVerifier;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameRoomTest {

    private static GameRoom gameRoom;



    @BeforeAll
    static void setup(){
        gameRoom  = new GameRoom();

    }

    @Test
    void drawCard() {

        //testet ob von discardPile gezogen werden kann
        assertTrue(gameRoom.drawCard("username", true).isSuccess());
        assertEquals(new Result<>("discardPile is empty").getValue(), gameRoom.drawCard("username", true).getValue());
        //testet das ziehen vom normalen Stapel
        assertTrue(gameRoom.drawCard("username", false).isSuccess());

    }

    @Test
    void playPhase() {

        //testet ob gueltige Phase korrekt ausgespielt wird
        assertTrue(gameRoom.playPhase("username").isSuccess());

        //testet ob nicht gueltige Phase abgefangen wird
        assertEquals(new Result<>("ungueltige Phase"), gameRoom.playPhase("username").getValue());
    }

    @Test
    void dockCard() {

        //testet ob Karte erfolgreich bei anderen Spieler angelegt wird
        assertTrue(gameRoom.dockCard("usernamePlay", "usernameDock").isSuccess());

        //testet ob nicht anlegbare Karte abgefangen wird
        assertEquals(new Result<>("Karte hier nicht anlegbar").getValue(), gameRoom.dockCard("usernamePlay", "usernameDock").getValue());
    }

    @Test
    void discardCard() {
        //testet ob Karte korrekt abgeworfen wird
        assertTrue(gameRoom.discardCard("username").isSuccess());
    }

    @Test
    void sendMessage() {

        //testet ob message korrekt gesendet wird
        assertTrue(gameRoom.sendMessage(new Message("hostname", "HelloWorld", "15.3.12 13:35", "username" )).isSuccess());
        //testet, ob falscher Sender abgefangen wird
        assertEquals(new Result<>("dieser Spieler ist nicht in Lobby"),gameRoom.sendMessage(new Message("unknownHostname", "HelloWorld", "15.3.12 13:35", "username" )).getValue());
        //testet ob falscher receiver abgefangen wird
        assertEquals(new Result<>("dieser Spieler ist nicht in Lobby"), gameRoom.sendMessage(new Message("hostname", "HelloWorld", "15.3.12 13:35", "unknownHostname" )).getValue());

    }

}