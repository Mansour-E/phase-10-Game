package de.sep.gruppe04.phase10client.main_menu;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.interfaces.IAccount;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.Stat;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.rmi.RemoteException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class StatsController {
    private static final Logger logger = Logger.getLogger("StatsController");

    @FXML
    public Label playedGamesLabel;
    @FXML
    public Label wonGamesLabel;
    @FXML
    public Label lostGamesLabel;
    @FXML
    public Label winRateLabel;
    @FXML
    public Label timePlayedLabel;

    static IAccount accountStub = null;

    @FXML
    public void initialize() {
        accountStub = RMIConnection.connectToAccount();

        if (accountStub != null) {
            logger.log(Level.INFO, "Client(Account): Stub geladen");
            try {
                Result<Stat> statResult = accountStub.stats(App.getCurrentUser());

                if (statResult.isSuccess()) {
                    logger.log(Level.INFO, "Stats wurden geladen");

                    Stat stats = statResult.getValue();

                    playedGamesLabel.setText(String.valueOf(stats.nrPlayed()));
                    wonGamesLabel.setText(String.valueOf(stats.nrWon()));
                    lostGamesLabel.setText(String.valueOf(stats.nrLost()));
                    winRateLabel.setText(String.valueOf(stats.winRate()));
                    timePlayedLabel.setText(stats.timePlayed());
                } else {
                    logger.log(Level.WARNING, statResult.getError());
                }
            } catch (RemoteException exception) {
                logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server");
                exception.printStackTrace();
            }
        } else {
            logger.log(Level.WARNING, "Client(Account): Stub konnte nicht geladen werden");
        }
    }

    /**
     * Der "Zurück" Knopf wurde gedrückt.
     * Der Nutzer landet im Hauptmenü.
     */
    @FXML
    protected void onBackPressed() {
        App.switchScene("main_menu/main_menu.fxml");
    }
}
