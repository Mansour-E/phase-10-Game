module de.sep.gruppe04.phase10client {
    requires javafx.controls;
    requires javafx.fxml;
            
                            
    opens de.sep.gruppe04.phase10client to javafx.fxml;
    exports de.sep.gruppe04.phase10client;
}