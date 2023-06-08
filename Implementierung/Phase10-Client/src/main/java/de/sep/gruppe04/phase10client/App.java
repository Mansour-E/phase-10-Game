package de.sep.gruppe04.phase10client;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class App extends Application {
    private static String currentUser = "";

    @Override
    public void start(Stage stage) throws IOException {
        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("login/login.fxml")), null, new JavaFXBuilderFactory());
        Scene scene = stage.getScene();

        if (scene == null) {
            scene = new Scene(page,1280, 720);
            stage.setScene(scene);
        } else {
            stage.getScene().setRoot(page);
        }
        stage.sizeToScene();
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
}
