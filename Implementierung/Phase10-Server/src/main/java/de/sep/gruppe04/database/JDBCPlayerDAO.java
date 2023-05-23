package de.sep.gruppe04.database;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCPlayerDAO implements PlayerDAO{
    private Connection connection = null;

    public void startConnection() {
        Dotenv dotenv = Dotenv.load();

        try {
            Class.forName("org.mariadb.jdbc.Driver");

            if(connection == null) {
                connection = DriverManager.getConnection("jdbc:mariadb://45.131.66.123/sepPhaseZehn", "phaseZehnBackend", dotenv.get("DB_PW"));
            }
        } catch (ClassNotFoundException exception) {
            // TODO: Log
            exception.printStackTrace();
        } catch (SQLException exception) {
            // TODO: Log
            exception.printStackTrace();
        }
    }
    @Override
    public void insert(DBPlayer dbPlayer) {
        PreparedStatement statement = null;

        try {
            statement = connection.prepareStatement("INSERT INTO players (username, password, gamesPlayed, gamesWon, timePlayed) VALUES (?, ?, ?, ?, ?)");
            statement.setString(1, dbPlayer.getUsername());
            statement.setString(2, dbPlayer.getPassword());
            statement.setInt(3, dbPlayer.getGamesPlayed());
            statement.setInt(4, dbPlayer.getGamesWon());
            statement.setInt(5, dbPlayer.getTimePlayed());

            statement.executeUpdate();

        } catch (SQLException exception) {
            // TODO: Log
            exception.printStackTrace();

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

            } catch (SQLException exception) {
                // TODO: Log
                exception.printStackTrace();
            }
        }
    }

    @Override
    public DBPlayer select(String username) {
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
            // TODO: Log
            exception.printStackTrace();

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

            } catch (SQLException exception) {
                // TODO: Log
                exception.printStackTrace();
            }
        }

        return dbPlayer;
    }

    @Override
    public void update(DBPlayer dbPlayer) {
        PreparedStatement statement = null;

        try {
            statement = connection.prepareStatement("UPDATE players SET username = ?, password = ?, gamesPlayed = ?, gamesWon = ?, timePlayed = ?");
            statement.setString(1, dbPlayer.getUsername());
            statement.setString(2, dbPlayer.getPassword());
            statement.setInt(3, dbPlayer.getGamesPlayed());
            statement.setInt(4, dbPlayer.getGamesWon());
            statement.setInt(5, dbPlayer.getTimePlayed());

            statement.executeUpdate();

        } catch (SQLException sqlException) {
            // TODO: Log
            sqlException.printStackTrace();

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

            } catch (SQLException sqlException) {
                // TODO: Log
                sqlException.printStackTrace();
            }
        }
    }

    @Override
    public void delete(String username) {
        PreparedStatement statement = null;

        try {
            statement = connection.prepareStatement("DELETE FROM players WHERE username = ?");
            statement.setString(1, username);
            statement.executeUpdate();

        } catch (SQLException sqlException) {
            // TODO: Log
            sqlException.printStackTrace();

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

            } catch (SQLException sqlException) {
                // TODO: Log
                sqlException.printStackTrace();
            }
        }
    }

    public void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException exception) {
                // TODO: Log
                exception.printStackTrace();
            }
        }
    }
}
