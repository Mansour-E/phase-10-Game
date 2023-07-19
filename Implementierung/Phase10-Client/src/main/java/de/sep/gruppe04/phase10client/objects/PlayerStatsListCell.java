package de.sep.gruppe04.phase10client.objects;

import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.GridPane;

@ExcludeFromCoverage
public class PlayerStatsListCell extends ListCell<String> {
    public final PlayerGameStats player;

    /**
     * Konstruktor für eine List-Cell, die einen Spieler mit seiner Phase und seinen Punkten anzeigt
     *
     * @param player Objekt des Spielers, welcher repräsentiert werden soll
     */
    public PlayerStatsListCell(PlayerGameStats player) {
        super();

        this.player = player;
    }

    /**
     * Setzt den Text des Labels, in welchem der Nutzername steht
     *
     * @param text  Text, der im Label stehen soll
     * @param empty Gibt an, ob die Zelle leer ist
     */
    @Override
    public void updateItem(String text, boolean empty) {
        super.updateItem(text, empty);

        setEditable(false);

        if (text != null) {
            Label label = new Label(text);

            GridPane pane = new GridPane();
            pane.getStyleClass().add("gridpane");
            pane.add(label, 0, 0);
            setGraphic(pane);
        } else {
            setText(null);
            setGraphic(null);
        }
    }
}
