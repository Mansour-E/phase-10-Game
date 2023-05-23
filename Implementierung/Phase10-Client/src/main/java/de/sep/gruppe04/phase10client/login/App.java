package de.sep.gruppe04.phase10client.login;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    private Stage stage;

    @Override
    public void start(Stage stage) throws IOException {
        this.stage = stage;
        gotoLogin();
        stage.show();

        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Anmelden");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    public void gotoLogin() {
        try {
            replaceSceneContent("login.fxml");
        } catch (IOException exception) {
            // TODO: Log
            exception.printStackTrace();
        }
    }

    public void gotoRegister() {
        try {
            replaceSceneContent("register.fxml");
        } catch (IOException exception) {
            // TODO: Log
            exception.printStackTrace();
        }
    }

    private Parent replaceSceneContent(String fxml) throws IOException {
        Parent page = FXMLLoader.load(App.class.getResource(fxml), null, new JavaFXBuilderFactory());
        Scene scene = stage.getScene();

        if (scene == null) {
            scene = new Scene(page,1280, 720);
            scene.getStylesheets().add(App.class.getResource("").toExternalForm()); // TODO
            stage.setScene(scene);
        } else {
            stage.getScene().setRoot(page);
        }
        stage.sizeToScene();
        return page;
    }
}
