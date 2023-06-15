package de.sep.gruppe04.phase10client.main_menu;

import de.sep.gruppe04.phase10client.App;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleButton;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.prefs.Preferences;
import java.util.stream.IntStream;

public class SettingsController {
    private static final Logger logger = Logger.getLogger("SettingsController");

    Preferences prefs = Preferences.userNodeForPackage(de.sep.gruppe04.phase10client.App.class);

    @FXML
    public Slider resolutionSlider;
    @FXML
    public Label resolutionLabel;
    @FXML
    public Slider musicSlider;
    @FXML
    public Slider gameSlider;
    @FXML
    public ToggleButton toggleFullscreenButton;

    private final String[] resolutions = {"640 × 480", "1280 × 720", "1920 × 1080", "2560 × 1440", "3840 × 2160"};
    // TODO: Mehr Auflösungen

    @FXML
    public void initialize() {
        resolutionSlider.setMax(resolutions.length - 1);
        resolutionSlider.setValue(indexOf(prefs.get("phase10_resolution", "1280 × 720")));
        resolutionSlider.valueProperty().addListener((obs, oldValue, newValue) -> {
            resolutionLabel.setText(resolutions[newValue.intValue()]);
        });

        resolutionLabel.setText(resolutions[(int) resolutionSlider.getValue()]);

        boolean fullscreen = prefs.getBoolean("phase10_fullscreen", false);
        toggleFullscreenButton.setText(fullscreen ? "An" : "Aus");
    }

    @FXML
    protected void onResolutionChanged() {
        String resolution = resolutions[(int) resolutionSlider.getValue()];

        logger.log(Level.INFO, "Resolution changed to " + resolution);

        prefs.put("phase10_resolution", resolution);
        App.updateResolution(resolution);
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
        boolean oldFullscreen = prefs.getBoolean("phase10_fullscreen", false);

        boolean fullscreen = !oldFullscreen;

        logger.log(Level.INFO, "Fullscreen changed to " + (fullscreen ? "on" : "off"));

        prefs.putBoolean("phase10_fullscreen", fullscreen);

        toggleFullscreenButton.setText(fullscreen ? "An" : "Aus");

        App.updateFullscreen(fullscreen);
    }

    @FXML
    protected void onShowStatsPressed() throws IOException {
        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("main_menu/stats.fxml")), null, new JavaFXBuilderFactory());

        Stage stage = (Stage) toggleFullscreenButton.getScene().getWindow();

        stage.getScene().setRoot(page);
    }

    @FXML
    protected void onBackPressed() throws IOException {
        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("main_menu/main_menu.fxml")), null, new JavaFXBuilderFactory());

        Stage stage = (Stage) toggleFullscreenButton.getScene().getWindow();

        stage.getScene().setRoot(page);
    }

    @FXML
    protected void onDeleteAccountPressed() throws IOException {
        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("main_menu/delete_account.fxml")), null, new JavaFXBuilderFactory());

        Stage stage = (Stage) toggleFullscreenButton.getScene().getWindow();

        stage.getScene().setRoot(page);
    }

    public int indexOf(String value) {
        return IntStream.range(0, resolutions.length).filter(i -> resolutions[i].equals(value)).findFirst().orElse(-1);
    }
}
