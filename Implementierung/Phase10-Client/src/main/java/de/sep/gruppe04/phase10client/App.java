package de.sep.gruppe04.phase10client;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;
import java.util.prefs.Preferences;

public class App extends Application {
    Preferences prefs = Preferences.userNodeForPackage(de.sep.gruppe04.phase10client.App.class);

    private static String currentUser = "";
    private static Stage stage;

    @Override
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

    public static void main(String[] args) {
        launch();
    }

    public static String getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(String newCurrentUser) {
        currentUser = newCurrentUser;
    }

    public static void updateResolution(String resolution) {
        stage.setWidth(Integer.parseInt(resolution.split(" × ")[0]));
        stage.setHeight(Integer.parseInt(resolution.split(" × ")[1]));
    }

    public static void updateFullscreen(boolean fullscreen) {
        stage.setFullScreen(fullscreen);
    }
}
