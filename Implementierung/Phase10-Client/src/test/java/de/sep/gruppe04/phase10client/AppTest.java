package de.sep.gruppe04.phase10client;

import de.sep.gruppe04.phase10shared.objects.Lobby;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.platform.engine.support.hierarchical.Node;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.*;

class AppTest {

    private static Stage stageMock;
    private static FXMLLoader loaderMock;
    private static Node nodeMock;
    private static App testApp;

    @BeforeAll
    public static void setup() throws IOException {
        stageMock = mock(Stage.class);
        loaderMock = mock(FXMLLoader.class);
        nodeMock = mock(Node.class);
        when(loaderMock.load()).thenReturn(nodeMock);
        testApp = new App();

        Platform.startup(() -> {
            try {
                testApp.start(stageMock);
            } catch (IOException e) {
                fail();
            }
        });
    }

    @Test
    void appTest() {
    }

    @Test
    void getSetUser() {
        testApp.setCurrentUser("TestUser");
        assertEquals("TestUser", testApp.getCurrentUser());
    }

    @Test
    void getSetLobby() {
        Lobby testLobby = new Lobby("testHost");
        testApp.setCurrentLobby(testLobby);
        assertEquals(testLobby, testApp.getCurrentLobby());
    }

    @Test
    void resolution() {
        testApp.updateResolution("800 × 600");
        verify(stageMock).setWidth(800);
        verify(stageMock).setHeight(600);
    }

    @Test
    void fullscreen() {
        testApp.updateFullscreen(true);
        verify(stageMock).setFullScreen(true);
    }

    @Test
    void switchScene() throws IOException {
        when(loaderMock.load()).thenReturn(nodeMock);
        //testApp.switchScene("de/sep/gruppe04/phase10client/lobby/lobby.fxml");
        //verify(stageMock).getScene();
    }
}