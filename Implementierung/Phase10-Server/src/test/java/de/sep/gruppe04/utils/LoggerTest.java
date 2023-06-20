package de.sep.gruppe04.utils;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoggerTest {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    File logFile = new File("logs/" + LocalDateTime.now().format(formatter) + ".log");

    @AfterEach
    public void teardownEach() {
        try {
            Files.deleteIfExists(logFile.toPath());
            Files.deleteIfExists(Paths.get("logs"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void createLogFile() {
        // Testet, ob die .log-Datei erstellt werden kann

        // Given
        try {
            Files.deleteIfExists(logFile.toPath());
            Files.deleteIfExists(Paths.get("logs"));
        } catch (IOException exception) {
            exception.printStackTrace();
        }

        assertFalse(logFile.exists());
        assertFalse(new File("logs").exists());

        // When
        Logger.createLogFile();

        // Then
        assertTrue(new File("logs").exists());
        assertTrue(logFile.exists());
    }

    @Test
    void createLogFileButFileExists() {
        // Testet, ob die .log-Datei bestehen bleibt, wenn diese schon existiert

        // Given
        try {
            Files.createDirectories(Path.of("logs"));
            logFile.createNewFile();
        } catch (IOException exception) {
            exception.printStackTrace();
        }

        // When
        Logger.createLogFile();

        // Then
        assertTrue(new File("logs").exists());
        assertTrue(logFile.exists());
    }

    @Test
    void log() {
        // Given
        try {
            Files.createDirectories(Path.of("logs"));
            logFile.createNewFile();
        } catch (IOException exception) {
            exception.printStackTrace();
        }
        assertTrue(new File("logs").exists());
        assertTrue(logFile.exists());

        // When
        Logger.log(Level.INFO, "Test", "Test-Nachricht");

        // Then
        try {
            List<String> content = Files.readAllLines(logFile.toPath(), StandardCharsets.UTF_8);

            assertTrue(content.get(0).contains("Test-Nachricht"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
