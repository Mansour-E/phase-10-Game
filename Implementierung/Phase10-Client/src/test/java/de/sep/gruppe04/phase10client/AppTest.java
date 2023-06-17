package de.sep.gruppe04.phase10client;

import javafx.stage.Stage;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AppTest {

    @Test
    void appTest() throws IOException {
        Stage testStage = new Stage();
        App testApp = new App();

        //testApp.start(testStage);
    }

    @Test
    void get_set() {
        App testApp = new App();
        testApp.setCurrentUser("TestUser");
        assertEquals("TestUser", testApp.getCurrentUser());
    }

    @Test
    void nullParam() {
        App testApp = new App();
        assertThrows(IOException.class, () -> testApp.start(null));
    }
}