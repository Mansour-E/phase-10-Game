package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.interfaces.client.ILobbyListener;
import de.sep.gruppe04.phase10shared.interfaces.server.IJoinedLobby;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;

public class JoinedLobby implements IJoinedLobby {
    /**
     * Registriert den Listener für die Lobby
     * @param listener Der Listener, der registriert werden soll
     */
    @Override
    public void register(ILobbyListener listener) {

    }

    /**
     * Lässt einen Nutzer, das Spiel verlassen
     * @param username Name des Nutzers, der das Spiel verlassen will
     * @return Ein Result, welches angibt, ob das Verlassen erfolgreich war
     */
    @Override
    public Result<Integer> leave(String username) {
        return null;
    }

    /**
     * Lässt einen Nutzer eine Nachricht versenden
     * @param message Nachricht bestehend aus der eigentlichen Nachricht, einem Time-Stamp und dem Absender
     * @return Ein Result, welches angibt, ob die Nachricht gesendet wurde
     */
    @Override
    public Result<Integer> sendMessage(Message message) {
        return null;
    }
}
