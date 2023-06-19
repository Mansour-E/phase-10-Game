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
    void getSetUser() {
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
    void getSetLobby() {
        App testApp = new App();
        Lobby testLobby = new Lobby("testHost");
        testApp.setCurrentLobby(testLobby);
        assertEquals(testLobby, testApp.getCurrentLobby());
    }

    @Test
    void resolution() {
        App testApp = new App();
        Stage testStage = new Stage();
        testApp.launch();
        testApp.updateResolution("800 × 600");
        testApp.updateFullscreen(true);
        //assertEquals("(800 × 600", testApp.prefs.get(resolution()));
        //assertEquals(true, testApp.prefs.getBoolean(resolution()));
    }

}