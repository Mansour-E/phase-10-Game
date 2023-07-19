package de.sep.gruppe04.phase10client.objects;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.ILobbies;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.Result;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.GridPane;

import java.rmi.RemoteException;
import java.util.logging.Level;
import java.util.logging.Logger;

@ExcludeFromCoverage
public class LobbyButtonListCell extends ListCell<String> {
    private static final Logger logger = Logger.getLogger("LobbyButtonListCell");

    public final Lobby lobby;
    private final ILobbies lobbiesStub;

    /**
     * Konstruktor für eine List-Cell, die eine Lobby mit "Beitreten" Knopf repräsentiert
     *
     * @param lobby       Objekt der Lobby, welche repräsentiert werden soll
     * @param lobbiesStub Die Verbindung zum Server, mit der man beitreten kann
     */
    public LobbyButtonListCell(Lobby lobby, ILobbies lobbiesStub) {
        super();

        this.lobby = lobby;
        this.lobbiesStub = lobbiesStub;
    }

    /**
     * Setzt den Text des Labels, in welchem Host und Nutzeranzahl der Lobby stehen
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

            Button lobbyButton = new Button("Beitreten");
            lobbyButton.setOnAction(actionEvent -> {
                try {
                    Result<Lobby> joinResult = lobbiesStub.join(lobby.host, App.getCurrentUser());

                    if (joinResult.isSuccess()) {
                        App.setCurrentLobby(lobby);
                        App.setCurrentLobby(joinResult.getValue());

                        App.switchScene("lobby/lobby.fxml");
                    } else {
                        logger.log(Level.WARNING, joinResult.getError());
                    }
                } catch (RemoteException exception) {
                    logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
                    exception.printStackTrace();
                }
            });

            GridPane pane = new GridPane();
            pane.getStyleClass().add("gridpane");
            pane.add(label, 0, 0);
            pane.add(lobbyButton, 1, 0);
            setGraphic(pane);
        } else {
            setText(null);
            setGraphic(null);
        }
    }
}
