package de.sep.gruppe04.phase10client.game_room;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.objects.PlayerGameStats;
import de.sep.gruppe04.phase10client.objects.PlayerStatsListCell;
import de.sep.gruppe04.phase10client.util.PlayerGameStatsComparator;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.util.Objects;

public class AfterGameController {
    private final ObservableList<PlayerStatsListCell> listViewData = FXCollections.observableArrayList();

    @FXML
    public Label nameLabel;
    @FXML
    public ListView<PlayerStatsListCell> playerListView = new ListView<>();

    @FXML
    protected void initialize() {
        // Titel-Text setzten
        nameLabel.setText("Spielraum von " + App.getCurrentLobby().host);

        // Spieler füllen
        for (PlayerGameStats player : App.getPlayerGameStatsList()) {
            PlayerStatsListCell cell = new PlayerStatsListCell(player);
            listViewData.add(cell);
        }

        listViewData.sort(new PlayerGameStatsComparator());

        for (int i = 0; i < listViewData.size(); i++) {
            PlayerStatsListCell cell = listViewData.get(i);

            cell.updateItem((i + 1) + ". " + cell.player.username() + " | Phase: " + cell.player.phase() + " | Punkte: " + cell.player.points(), false);
        }

        playerListView.setItems(listViewData);

        playerListView.getParent().getStylesheets().add(Objects.requireNonNull(App.class.getResource("lobby/list-cell.css")).toString());

        App.setCurrentLobby(null);
    }

    @FXML
    protected void onBackPressed() {
        App.setPlayerGameStatsList(null);

        App.switchScene("main_menu/main_menu.fxml");
    }
}
