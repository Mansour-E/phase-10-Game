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
    private static App testApp;

    @BeforeAll
    public static void setup() throws IOException {
        FXMLLoader loaderMock = mock(FXMLLoader.class);
        Node<?> nodeMock = mock(Node.class);
        stageMock = mock(Stage.class);
        testApp = new App();

        when(loaderMock.load()).thenReturn(nodeMock);

        Platform.startup(() -> {
            try {
                testApp.start(stageMock);
            } catch (IOException e) {
                fail();
            }
        });
    }

    @Test
    void getSetUser() {
        // When
        App.setCurrentUser("TestUser");

        // Then
        assertEquals("TestUser", App.getCurrentUser());
    }

    @Test
    void getSetLobby() {
        // Given
        Lobby testLobby = new Lobby("testHost");

        // When
        App.setCurrentLobby(testLobby);

        // Then
        assertEquals(testLobby, App.getCurrentLobby());
    }

    @Test
    void resolution() {
        // When
        App.updateResolution("800 × 600");

        // Then
        verify(stageMock).setWidth(800);
        verify(stageMock).setHeight(600);
    }

    @Test
    void fullscreen() {
        // When
        App.updateFullscreen(true);

        // Then
        verify(stageMock).setFullScreen(true);
    }
}