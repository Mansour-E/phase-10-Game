package de.sep.gruppe04.phase10client.implementations;

import de.sep.gruppe04.phase10shared.interfaces.client.ILobbyListener;
import de.sep.gruppe04.phase10shared.objects.Message;

public class LobbyListener implements ILobbyListener {
    /**
     * Teilt allen nötigen Clients mit, dass ein Nutzer der Lobby beigetreten ist
     * @param username Der Name des Nutzers
     */
    @Override
    public void playerJoined(String username) {

    }

    /**
     * Teilt allen nötigen Clients mit, dass ein Nutzer die Lobby verlassen hat
     * @param username Der Name des Nutzers
     */
    @Override
    public void playerLeft(String username) {

    }

    /**
     * Teilt allen nötigen Clients mit, dass ein Bot der Lobby hinzugefügt wurde
     * @param username Der Name des Bots
     */
    @Override
    public void botAdded(String username) {

    }

    /**
     * Teilt allen nötigen Clients mit, dass ein Bot aus der Lobby entfernt wurde
     * @param username Der Name des Bots
     */
    @Override
    public void botRemoved(String username) {

    }

    /**
     * Teilt allen nötigen Clients mit, dass der Host die Lobby verlassen hat
     */
    @Override
    public void hostLeft() {

    }

    /**
     * Teilt allen nötigen Clients mit, dass eine Nachricht gesendet wurde
     * @param message Nachricht bestehend aus der eigentlichen Nachricht, einem Time-Stamp und dem Absender
     */
    @Override
    public void messageSent(Message message) {

    }
}
