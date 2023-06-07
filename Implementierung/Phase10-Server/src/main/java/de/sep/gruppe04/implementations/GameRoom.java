package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.interfaces.client.IGameRoomListener;
import de.sep.gruppe04.phase10shared.interfaces.server.IGameRoom;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;

public class GameRoom implements IGameRoom {
    /**
     * Registriert den Listener für den Spielraum
     * @param listener Der Listener, der registriert werden soll
     */
    @Override
    public void register(IGameRoomListener listener) {

    }

    /**
     * Lässt einen Nutzer eine Karte ziehen
     * @param username Nutzername, des Nutzers, der zieht
     * @param fromDiscardPile Gibt an, ob vom Ablagestapel gezogen wird
     * @return Ein Result, welches angibt, ob der Zug erfolgreich war
     */
    @Override
    public Result<Integer> drawCard(String username, boolean fromDiscardPile) {
        return null;
    }

    /**
     * Lässt einen Nutzer eine Phase auspsielen
     * @param username Nutzername, des Nutzers, der eine Phase spielt
     * @return Ein Result, welches angibt, ob der Zug erfolgreich war
     */
    @Override
    public Result<Integer> playPhase(String username) {
        return null;
    }

    /**
     * Lässt einen Nutzer eine Karte an eine Phase anlegen
     * @param username Nutzername, des Nutzers, der eine Karte an eine Phase anlegen will
     * @param usernameToDock Nutzername, des Nutzers, an wessen Phase die Karte angelegt werden soll
     * @return Ein Result, welches angibt, ob der Zug erfolgreich war
     */
    @Override
    public Result<Integer> dockCard(String username, String usernameToDock) {
        return null;
    }

    /**
     * Lässt einen Nutzer eine Karte ablegen
     * @param username Nutzername, des Nutzers, der eine Karte ablegt
     * @return Ein Result, welches angibt, ob der Zug erfolgreich war
     */
    @Override
    public Result<Integer> discardCard(String username) {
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
