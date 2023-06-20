package de.sep.gruppe04.phase10client;

import de.sep.gruppe04.phase10shared.objects.Lobby;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.prefs.Preferences;

public class App extends Application {
    private static final Logger logger = Logger.getLogger("App");

    private final Preferences prefs = Preferences.userNodeForPackage(de.sep.gruppe04.phase10client.App.class);

    private static String currentUser = "";
    private static Lobby currentLobby = null;

    private static Stage stage;

    public static void main(String[] args) {
        launch();
    }

    @Override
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

        stage.show();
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

    public static void updateResolution(String resolution) {
        stage.setWidth(Integer.parseInt(resolution.split(" × ")[0]));
        stage.setHeight(Integer.parseInt(resolution.split(" × ")[1]));
    }

    public static String getResolution() {
        return (stage.getWidth() +" × "+ stage.getHeight());
    }

    public static void updateFullscreen(boolean fullscreen) {
        stage.setFullScreen(fullscreen);
    }

    public static boolean fullscreenEnabled() {
        return stage.isFullScreen();
    }

    /**
     * Wechselt die Szene
     * @param scene Pfad zur Szene, zu der gewechselt werden soll
     */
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
}
