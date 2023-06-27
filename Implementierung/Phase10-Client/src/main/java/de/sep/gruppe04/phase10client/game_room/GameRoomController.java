package de.sep.gruppe04.phase10client.game_room;

import de.sep.gruppe04.phase10client.App;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.util.logging.Logger;

public class GameRoomController {
    private static final Logger logger = Logger.getLogger("GameRoomController");

    @FXML
    public Label lobbyLabel;
    @FXML
    public TextArea chatArea;
    @FXML
    public Label ownNameLabel;

    @FXML
    protected void initialize() {
        // Titel-Text setzten
        lobbyLabel.setText("Spielraum von " + App.getCurrentLobby().host);
    }
}
