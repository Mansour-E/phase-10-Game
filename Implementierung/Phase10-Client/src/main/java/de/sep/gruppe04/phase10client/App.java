package de.sep.gruppe04.phase10client;

import de.sep.gruppe04.phase10client.objects.PlayerGameStats;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.prefs.Preferences;

public class App extends Application {
    private static final Logger logger = Logger.getLogger("App");
    private static String currentUser = "";
    private static Lobby currentLobby = null;
    private static List<PlayerGameStats> playerGameStatsList = null;
    private static Stage stage;
    private final Preferences prefs = Preferences.userNodeForPackage(de.sep.gruppe04.phase10client.App.class);

    @ExcludeFromCoverage
    public static void main(String[] args) {
        launch();
    }

    public static String getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(String newCurrentUser) {
        currentUser = newCurrentUser;
    }

    public static Lobby getCurrentLobby() {
        return currentLobby;
    }

    public static void setCurrentLobby(Lobby newCurrentLobby) {
        currentLobby = newCurrentLobby;
    }

    public static List<PlayerGameStats> getPlayerGameStatsList() {
        return playerGameStatsList;
    }

    public static void setPlayerGameStatsList(List<PlayerGameStats> playerGameStatsList) {
        App.playerGameStatsList = playerGameStatsList;
    }

    /**
     * Ändert die Auflösung des Programms
     *
     * @param resolution Die neue Auflösung
     */
    public static void updateResolution(String resolution) {
        stage.setWidth(Integer.parseInt(resolution.split(" × ")[0]));
        stage.setHeight(Integer.parseInt(resolution.split(" × ")[1]));
    }

    /**
     * Setzt den Vollbildmodus auf an oder aus
     *
     * @param fullscreen Gibt an, ob der Vollbildmodus an oder aus ist
     */
    public static void updateFullscreen(boolean fullscreen) {
        stage.setFullScreen(fullscreen);
    }

    /**
     * Wechselt die Szene
     *
     * @param scene Pfad zur Szene, zu der gewechselt werden soll
     */
    @ExcludeFromCoverage
    public static void switchScene(String scene) {
        logger.log(Level.INFO, "Fenster wird zu \"{0}\" gewechselt", scene);

        try {
            Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource(scene)), null, new JavaFXBuilderFactory());
            stage.getScene().setRoot(page);
        } catch (IOException exception) {
            logger.log(Level.WARNING, "Fehler beim Wechsel des Fensters:");
            exception.printStackTrace();
        }
    }

    @Override
    @ExcludeFromCoverage
    @SuppressWarnings("java:S2696")
    public void start(Stage stage) throws IOException {
        App.stage = stage;

        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("login/login.fxml")), null, new JavaFXBuilderFactory());
        Scene scene = stage.getScene();

        if (scene == null) {
            String resolution = prefs.get("phase10_resolution", "1280 × 720");
            int width = Integer.parseInt(resolution.split(" × ")[0]);
            int height = Integer.parseInt(resolution.split(" × ")[1]);

            scene = new Scene(page, width, height);
            stage.setScene(scene);
        } else {
            stage.getScene().setRoot(page);
        }

        boolean fullscreen = prefs.getBoolean("phase10_fullscreen", false);
        stage.setFullScreen(fullscreen);

        stage.setTitle("Phase 10");

        File imageFolder = new File(Objects.requireNonNull(Thread.currentThread().getContextClassLoader().getResource("images")).getFile());
        File image = new File(imageFolder, "icon.png");
        stage.getIcons().add(new Image(String.valueOf(image.toURI())));

        stage.show();
    }
}
