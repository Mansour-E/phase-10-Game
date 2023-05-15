module de.sep.gruppe04.phase10client {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.rmi;
    requires de.sep.gruppe04.phase10shared;

    opens de.sep.gruppe04.phase10client to javafx.fxml;
    exports de.sep.gruppe04.phase10client;
}