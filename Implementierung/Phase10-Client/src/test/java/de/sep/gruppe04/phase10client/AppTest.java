package de.sep.gruppe04.phase10client;

import de.sep.gruppe04.phase10shared.objects.Lobby;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

class AppTest {

    private static MockedStatic<Stage> stageMock;
    private static App testApp;

    @BeforeAll
    public static void setup() {
        stageMock = mockStatic(Stage.class);
        testApp = new App();
    }


    @Test
    void appTest() {
        //appMock.when(() -> App.updateResolution("800 × 600")).;
        //assertTrue(appMock.updateResolution("800 × 600"));
        //assertEquals("(800 × 600", appMock.prefs.get(resolution()));
    }

    @Test
    void getSetUser() {
        testApp.setCurrentUser("TestUser");
        assertEquals("TestUser", testApp.getCurrentUser());
    }

    @Test
    void nullParam() {
        assertThrows(IOException.class, () -> testApp.start(null));
    }

    @Test
    void getSetLobby() {
        Lobby testLobby = new Lobby("testHost");
        testApp.setCurrentLobby(testLobby);
        assertEquals(testLobby, testApp.getCurrentLobby());
    }

    @Test
    void resolution() {
        //testApp.launch();
        //testApp.start(stageMock);
        testApp.updateResolution("800 × 600");
        testApp.updateFullscreen(true);
        assertEquals("800 × 600", testApp.getResolution());
        assertEquals(true, testApp.fullscreenEnabled());
    }

}