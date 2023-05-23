package de.sep.gruppe04.database;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCPlayerDAO implements PlayerDAO{
    private Connection connection = null;

    public void startConnection() {
        Dotenv dotenv = Dotenv.load();

        try {
            Class.forName("JDBCPlayerDAO");

            if(connection == null) {
                connection = DriverManager.getConnection("", "", dotenv.get("DB_PW"));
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

    }

    @Override
    public DBPlayer select(String username) {
        return null;
    }

    @Override
    public void update(DBPlayer player) {

    }

    @Override
    public void delete(String username) {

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
