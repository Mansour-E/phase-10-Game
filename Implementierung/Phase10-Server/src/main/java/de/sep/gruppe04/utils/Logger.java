package de.sep.gruppe04.utils;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;

public class Logger {
    private static final java.util.logging.Logger jLogger = java.util.logging.Logger.getLogger("Logger");

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private static final String PATH = "logs";
    private static final String FILE_NAME = LocalDateTime.now().format(formatter) + ".log";
    private static final File LOG_FILE = new File(String.join("/", PATH, FILE_NAME));

    /**
     * Erstellt eine Log-File, falls nötig
     */
    public static void createLogFile() {
        try {
            Files.createDirectories(Path.of(PATH));
        } catch (IOException e) {
            jLogger.log(Level.WARNING, "Fehler beim erstellen des logs Ordners");
            e.printStackTrace();
        }


        if (!LOG_FILE.exists()) {
            try {
                if (LOG_FILE.createNewFile()) {
                    jLogger.log(Level.INFO, "Neue .log Datei erstellt");
                } else {
                    jLogger.log(Level.WARNING, "Fehler beim erstellen der .log Datei");
                }
            } catch (IOException e) {
                jLogger.log(Level.WARNING, "Fehler beim erstellen der .log Datei");
                e.printStackTrace();
            }
        }
    }

    /**
     * Loggt eine Nachricht
     * @param level Level der Nachricht (INFO, WARNING, ...)
     * @param source Ort, an dem die Nachricht versendet wurde
     * @param message Die Nachricht, die geloggt werden soll
     */
    public static void log(Level level, String source, String message) {
        java.util.logging.Logger classLogger = java.util.logging.Logger.getLogger(source);
        classLogger.log(level, message);
        writeLogIntoFile(level, source, message);
    }

    /**
     * Schreibt eine Log-Nachricht in die Log-File
     * @param level Level der Nachricht (INFO, WARNING, ...)
     * @param source Ort, an dem die Nachricht versendet wurde
     * @param message Die Nachricht, die geloggt werden soll
     */
    private static void writeLogIntoFile(Level level, String source, String message) {
        try (BufferedWriter bufWriter = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
            String now = LocalDateTime.now().format(dateTimeFormatter);

            bufWriter.write("[" + now + "] ");
            bufWriter.write("[" + level.toString() + "] ");
            bufWriter.write("[" + source + "]: ");
            bufWriter.write(message + "\n");
        } catch (FileNotFoundException e) {
            jLogger.log(Level.WARNING, "Die .log Datei konnte nicht gefunden werden");
            e.printStackTrace();
        } catch (IOException e) {
            jLogger.log(Level.WARNING, "Unbekannter Fehler während in die .log Datei geschrieben wurde");
            e.printStackTrace();
        }
    }
}
