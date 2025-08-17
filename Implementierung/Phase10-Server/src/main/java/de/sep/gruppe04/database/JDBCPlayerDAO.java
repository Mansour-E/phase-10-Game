package de.sep.gruppe04.database;

import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.utils.Logger;
import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;

public class JDBCPlayerDAO implements PlayerDAO {
    private Connection connection = null;

    /**
     * Baut die Verbindung zur Datenbank auf
     */
    @ExcludeFromCoverage
    public void startConnection() {
        String methodSource = "JDBCPlayerDAO - startConnection";
        Logger.log(Level.INFO, methodSource, "Verbinde mit Datenbank");

        Dotenv dotenv = Dotenv.load();

        try {
            Class.forName("org.mariadb.jdbc.Driver");

            if (connection == null) {
                connection = DriverManager.getConnection("jdbc:mariadb://45.131.66.123/sepPhaseZehn", "phaseZehnBackend", dotenv.get("DB_PW"));
            }
        } catch (ClassNotFoundException exception) {
            Logger.log(Level.WARNING, methodSource, "Treiber für die Datenbank nicht gefunden: " + exception);
        } catch (SQLException exception) {
            Logger.log(Level.WARNING, methodSource, "Unbekannter Fehler beim Verbinden mit der Datenbank: " + exception);
        }
    }

    /**
     * Legt einen neuen Nutzer in der Datenbank an
     *
     * @param dbPlayer Der Nutzer der angelegt werden soll
     */
    @Override
    @ExcludeFromCoverage
    public void insert(DBPlayer dbPlayer) {
        String methodSource = "JDBCPlayerDAO - insert";
        Logger.log(Level.INFO, methodSource, "Füge neuen Spieler in Datenbank ein");

        PreparedStatement statement = null;

        try {
            statement = connection.prepareStatement("INSERT INTO players (username, password, gamesPlayed, gamesWon, timePlayed) VALUES (?, ?, ?, ?, ?)");
            fillStatement(statement, dbPlayer);

            statement.executeUpdate();

        } catch (SQLException exception) {
            Logger.log(Level.WARNING, methodSource, "Fehler beim Einfügen eines Spielers in die Datenbank: " + exception);

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

            } catch (SQLException exception) {
                Logger.log(Level.WARNING, methodSource, "Fehler beim Schließen des Statements, um einen Spieler einzufügen: " + exception);
            }
        }
    }

    /**
     * Wählt einen Nutzer aus der Datenbank
     *
     * @param username Name des Nutzers, der ausgewählt werden soll
     * @return Den ausgewählten Nutzer
     */
    @Override
    @ExcludeFromCoverage
    public DBPlayer select(String username) {
        String methodSource = "JDBCPlayerDAO - select";
        Logger.log(Level.INFO, methodSource, "Wähle Spieler aus Datenbank");

        DBPlayer dbPlayer = null;
        PreparedStatement statement = null;

        try {
            statement = connection.prepareStatement("SELECT * FROM players WHERE username = ?");
            statement.setString(1, username);

            var resultSet = statement.executeQuery();
            if (resultSet.next()) {
                dbPlayer = new DBPlayer(
                        resultSet.getString("username"),
                        resultSet.getString("password"),
                        resultSet.getInt("gamesPlayed"),
                        resultSet.getInt("gamesWon"),
                        resultSet.getInt("timePlayed")
                );
            }

        } catch (SQLException exception) {
            Logger.log(Level.WARNING, methodSource, "Fehler beim Auswählen eines Spielers aus der Datenbank: " + exception);

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

            } catch (SQLException exception) {
                Logger.log(Level.WARNING, methodSource, "Fehler beim Schließen des Statements, um einen Spieler auszuwählen: " + exception);
            }
        }

        return dbPlayer;
    }

    /**
     * Führt Änderungen an einem Nutzer durch
     *
     * @param dbPlayer Der geänderte Nutzer
     */
    @Override
    @ExcludeFromCoverage
    public void update(DBPlayer dbPlayer) {
        String methodSource = "JDBCPlayerDAO - update";
        Logger.log(Level.INFO, methodSource, "Update Spieler in Datenbank");

        PreparedStatement statement = null;

        try {
            statement = connection.prepareStatement("UPDATE players SET gamesPlayed = ?, gamesWon = ?, timePlayed = ? WHERE username = ?");
            statement.setInt(1, dbPlayer.getGamesPlayed());
            statement.setInt(2, dbPlayer.getGamesWon());
            statement.setInt(3, dbPlayer.getTimePlayed());
            statement.setString(4, dbPlayer.getUsername());

            statement.executeUpdate();

        } catch (SQLException exception) {
            Logger.log(Level.WARNING, methodSource, "Fehler beim Updaten eines Spielers in der Datenbank: " + exception);

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

            } catch (SQLException exception) {
                Logger.log(Level.WARNING, methodSource, "Fehler beim Schließen des Statements, um einen Spieler zu updaten: " + exception);
            }
        }
    }

    /**
     * Löscht einen Nutzer aus der Datenbank
     *
     * @param username Der Name des Nutzers, welcher gelöscht werden soll
     */
    @Override
    @ExcludeFromCoverage
    public void delete(String username) {
        String methodSource = "JDBCPlayerDAO - delete";
        Logger.log(Level.INFO, methodSource, "Lösche Spieler aus Datenbank");

        PreparedStatement statement = null;

        try {
            statement = connection.prepareStatement("DELETE FROM players WHERE username = ?");
            statement.setString(1, username);
            statement.executeUpdate();

        } catch (SQLException exception) {
            Logger.log(Level.WARNING, methodSource, "Fehler beim Löschen eines Spielers aus der Datenbank: " + exception);

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

            } catch (SQLException exception) {
                Logger.log(Level.WARNING, methodSource, "Fehler beim Schließen des Statements, um einen Spieler zu löschen: " + exception);
            }
        }
    }

    /**
     * Schließt die Verbindung zur Datenbank
     */
    @ExcludeFromCoverage
    public void closeConnection() {
        String methodSource = "JDBCPlayerDAO - closeConnection";
        Logger.log(Level.INFO, methodSource, "Schließe Verbindung");

        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException exception) {
                Logger.log(Level.WARNING, methodSource, "Fehler beim Schließen der Verbindung: " + exception);
            }
        }
    }

    /**
     * Füllt ein Statement mit allen Parametern, die ein DBPlayer hat
     *
     * @param statement Das Statement, das befüllt werden soll
     * @param dbPlayer  Der Nutzer, mit dem das Statement befüllt werden soll
     * @throws SQLException Tritt auf, falls das Statement oder die Daten fehlerhaft sind
     */
    @ExcludeFromCoverage
    private void fillStatement(PreparedStatement statement, DBPlayer dbPlayer) throws SQLException {
        statement.setString(1, dbPlayer.getUsername());
        statement.setString(2, dbPlayer.getPassword());
        statement.setInt(3, dbPlayer.getGamesPlayed());
        statement.setInt(4, dbPlayer.getGamesWon());
        statement.setInt(5, dbPlayer.getTimePlayed());
    }
}
