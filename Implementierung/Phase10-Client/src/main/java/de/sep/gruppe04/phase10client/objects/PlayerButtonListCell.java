package de.sep.gruppe04.phase10client.objects;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10shared.interfaces.ILobbyActions;
import de.sep.gruppe04.phase10shared.objects.LobbyPlayer;
import de.sep.gruppe04.phase10shared.objects.Result;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.GridPane;

import java.rmi.RemoteException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PlayerButtonListCell extends ListCell<String> {
    private static final Logger logger = Logger.getLogger("PlayerButtonListCell");

    public final LobbyPlayer player;
    private final boolean isHost;
    private final ILobbyActions lobbyStub;

    public PlayerButtonListCell(LobbyPlayer player, boolean isHost, ILobbyActions lobbyStub) {
        super();

        this.player = player;
        this.isHost = isHost;
        this.lobbyStub = lobbyStub;
    }

    @Override
    public void updateItem(String text, boolean empty) {
        super.updateItem(text, empty);

        setEditable(false);

        if (text != null) {
            Label label = new Label(text);


            Button kickButton = new Button(player.isBot() ? "Entfernen" : "Kicken");
            kickButton.setOnAction(actionEvent -> {
                try {
                    Result<Integer> kickResult = lobbyStub.kick(player.username(), player.isBot(), player.isHard(), App.getCurrentLobby().host);

                    if (!kickResult.isSuccess()) {
                        logger.log(Level.WARNING, kickResult.getError());
                    }
                } catch (RemoteException exception) {
                    logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
                    exception.printStackTrace();
                }
            });

            GridPane pane = new GridPane();
            pane.getStyleClass().add("gridpane");
            pane.add(label, 0, 0);
            if (isHost && !player.username().equals(App.getCurrentLobby().host)) pane.add(kickButton, 1, 0);
            setGraphic(pane);
        } else {
            setText(null);
            setGraphic(null);
        }
    }
}
