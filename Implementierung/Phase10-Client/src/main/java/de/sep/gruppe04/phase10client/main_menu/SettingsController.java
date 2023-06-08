package de.sep.gruppe04.phase10client.main_menu;

import de.sep.gruppe04.phase10client.App;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Parent;
import javafx.scene.control.ToggleButton;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class SettingsController {
    @FXML
    public ToggleButton toggleFullscreenButton;

    @FXML
    protected void onResolutionChanged() {
        // TODO
    }

    @FXML
    protected void onVolumeMusicChanged() {
        // TODO
    }

    @FXML
    protected void onVolumeGameChanged() {
        // TODO
    }

    @FXML
    protected void onFullscreenChanged() {
        // TODO
    }

    @FXML
    protected void onShowStatsPressed() {
        // TODO
    }

    @FXML
    protected void onBackPressed() throws IOException {
        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("main_menu/main_menu.fxml")), null, new JavaFXBuilderFactory());

        Stage stage = (Stage) toggleFullscreenButton.getScene().getWindow();

        stage.getScene().setRoot(page);
    }

    @FXML
    protected void onDeleteAccountPressed() {
        // TODO
    }
}
