package de.sep.gruppe04.database;

public interface PlayerDAO {
    void insert(DBPlayer dbPlayer);

    DBPlayer select(String username);

    void update(DBPlayer player);

    void delete (String username);
}
