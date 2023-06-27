module de.sep.gruppe04.phase10client {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.rmi;
    requires de.sep.gruppe04.phase10shared;
    requires java.logging;
    requires java.prefs;

    exports de.sep.gruppe04.phase10client.login;
    opens de.sep.gruppe04.phase10client.login to javafx.fxml;
    exports de.sep.gruppe04.phase10client.main_menu;
    opens de.sep.gruppe04.phase10client.main_menu to javafx.fxml;
    exports de.sep.gruppe04.phase10client.lobby;
    opens de.sep.gruppe04.phase10client.lobby to javafx.fxml;
    exports de.sep.gruppe04.phase10client;
    opens de.sep.gruppe04.phase10client to javafx.fxml;
    exports de.sep.gruppe04.phase10client.objects;
    opens de.sep.gruppe04.phase10client.objects to javafx.fxml;
    exports de.sep.gruppe04.phase10client.game_room;
    opens de.sep.gruppe04.phase10client.game_room to javafx.fxml;
}
