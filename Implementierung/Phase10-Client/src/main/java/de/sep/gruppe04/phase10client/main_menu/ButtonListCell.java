package de.sep.gruppe04.phase10client.main_menu;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.GridPane;

public class ButtonListCell extends ListCell<String> {

    public final String host;

    public ButtonListCell(String host) {
        super();

        this.host = host;
    }

    @Override
    public void updateItem(String text, boolean empty) {
        super.updateItem(text, empty);

        setEditable(false);
        setDisabled(true);

        if (text != null) {
            Label label = new Label(text);

            Button lobbyButton = new Button("Beitreten");
            lobbyButton.setOnAction(actionEvent -> {
                System.out.println("Join");
                // TODO: Open Lobby?
            });

            GridPane pane = new GridPane();
            pane.getStyleClass().add("gridpane");
            pane.add(label, 0, 0);
            pane.add(lobbyButton, 0, 1);
            setGraphic(pane);
        } else {
            setText(null);
            setGraphic(null);
        }
    }
}
