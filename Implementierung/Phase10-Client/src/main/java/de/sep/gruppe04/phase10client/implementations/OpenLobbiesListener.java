package de.sep.gruppe04.phase10client.implementations;

import de.sep.gruppe04.phase10client.main_menu.SearchLobbiesController;
import de.sep.gruppe04.phase10shared.interfaces.client.IOpenLobbiesListener;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class OpenLobbiesListener implements IOpenLobbiesListener {
    private final SearchLobbiesController controller;

     public OpenLobbiesListener(SearchLobbiesController controller) {
         this.controller = controller;
     }

    /**
     * Teilt allen nötigen Clients mit, dass eine Lobby geöffnet wurde
     * @param lobby Die neu geöffnete Lobby
     */
    @Override
    public void lobbyOpened(Lobby lobby) {
        controller.lobbyOpened(lobby);
    }
}
