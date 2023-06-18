package de.sep.gruppe04.phase10client;

import de.sep.gruppe04.phase10shared.objects.Lobby;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void appTest() throws IOException {
        Stage testStage = new Stage();
        App testApp = new App();

        //testApp.start(testStage);
    }

    @Test
    void get_set_User() {
        App testApp = new App();
        testApp.setCurrentUser("TestUser");
        assertEquals("TestUser", testApp.getCurrentUser());
    }

    @Test
    void nullParam() {
        App testApp = new App();
        assertThrows(IOException.class, () -> testApp.start(null));
    }

    @Test
    void get_set_Lobby(){
        App testApp = new App();
        Lobby testLobby = new Lobby("testHost");
        testApp.setCurrentLobby(testLobby);
        assertEquals(testLobby, testApp.getCurrentLobby());
    }
}