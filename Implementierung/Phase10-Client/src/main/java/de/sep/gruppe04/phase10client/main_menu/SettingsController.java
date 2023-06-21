package de.sep.gruppe04.phase10client.main_menu;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleButton;

import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.prefs.Preferences;
import java.util.stream.IntStream;

public class SettingsController {
    private static final Logger logger = Logger.getLogger("SettingsController");

    private final Preferences prefs = Preferences.userNodeForPackage(de.sep.gruppe04.phase10client.App.class);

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

    private final String[] resolutions = {"640 × 480", "800 × 600", "960 × 720", "1280 × 720", "1440 × 900", "1600 × 900","1600  × 1024", "1680 × 1050", "1768 × 992", "1920 × 1080", "2560 × 1440", "2880 × 1800", "3840 × 2160"};

    @FXML
    public void initialize() {
        resolutionSlider.setMax(resolutions.length - 1);
        resolutionSlider.setValue(indexOf(prefs.get("phase10_resolution", "1280 × 720")));
        resolutionSlider.valueProperty().addListener((obs, oldValue, newValue) -> resolutionLabel.setText(resolutions[newValue.intValue()]));

        resolutionLabel.setText(resolutions[(int) resolutionSlider.getValue()]);

        boolean fullscreen = prefs.getBoolean("phase10_fullscreen", false);
        toggleFullscreenButton.setText(fullscreen ? "An" : "Aus");
    }

    /**
     * Der Wert des Auflösung-Sliders hat sich verändert.
     * Die Auflösung muss aktualisiert werden.
     */
    @FXML
    protected void onResolutionChanged() {
        String resolution = resolutions[(int) resolutionSlider.getValue()];

        logger.log(Level.INFO, "Resolution changed to {0}", resolution);

        prefs.put("phase10_resolution", resolution);
        App.updateResolution(resolution);
    }

    /**
     * Der Wert des Musik-Sliders hat sich verändert.
     * Die Lautstärke der Musik muss angepasst werden.
     */
    @FXML
    protected void onVolumeMusicChanged() {
        // TODO
    }

    /**
     * Der Wert des Spiellautstärke-Sliders hat sich verändert.
     * Die Lautstärke der Spiellautstärke muss angepasst werden.
     */
    @FXML
    protected void onVolumeGameChanged() {
        // TODO
    }

    /**
     * Es wurde der Vollbildmodus aktiviert/deaktiviert.
     * Der Vollbildmodus muss angepasst werden.
     */
    @FXML
    protected void onFullscreenChanged() {
        boolean oldFullscreen = prefs.getBoolean("phase10_fullscreen", false);

        boolean fullscreen = !oldFullscreen;

        logger.log(Level.INFO, "Fullscreen changed to {0}", (fullscreen ? "on" : "off"));

        prefs.putBoolean("phase10_fullscreen", fullscreen);

        toggleFullscreenButton.setText(fullscreen ? "An" : "Aus");

        App.updateFullscreen(fullscreen);
    }

    /**
     * Der "Statistiken" Knopf wurde gedrückt.
     * Der Nutzer landet bei seinen Statistiken.
     */
    @FXML
    protected void onShowStatsPressed() {
        App.switchScene("main_menu/stats.fxml");
    }

    /**
     * Der "Zurück" Knopf wurde gedrückt.
     * Der Nutzer landet im Hauptmenü.
     */
    @FXML
    protected void onBackPressed() {
        App.switchScene("main_menu/main_menu.fxml");
    }

    /**
     * Der "Account löschen" Knopf wurde gedrückt.
     * Der Nutzer landet im Löschen-Fenster.
     */
    @FXML
    protected void onDeleteAccountPressed() {
        App.switchScene("main_menu/delete_account.fxml");
    }

    /**
     * Ermittelt den Index der Auflösung in der Liste aller Auflösungen
     * @param value Auflösung, deren Index gesucht wird
     * @return Index der Auflösung
     */
    @ExcludeFromCoverage
    public int indexOf(String value) {
        return IntStream.range(0, resolutions.length).filter(i -> resolutions[i].equals(value)).findFirst().orElse(-1);
    }
}
