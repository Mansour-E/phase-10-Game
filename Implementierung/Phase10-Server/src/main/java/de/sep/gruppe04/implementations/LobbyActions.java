package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.phase10shared.interfaces.ILobbyActions;
import de.sep.gruppe04.phase10shared.objects.LobbyPlayer;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;

import java.util.Random;

public class LobbyActions implements ILobbyActions {
    private final String[] botNames = new String[]{"Botty", "Wilhelm van Botingen", "Botman", "Sir Bottingham", "Botzilla", "Botimus Prime", "Botthoven", "Botta", "RoboBotnik", "Botch Skywalker", "Harry Botter"};

    private final Random random = new Random();

    public String[] getBotNames(){
        return botNames;
    }

    public Random getRandom(){
        return random;
    }
    /**
     * Fügt der Lobby einen Bot hinzu
     * @param hard Gibt an, ob der Bot schwer oder leicht ist
     * @return Ein Result, welches angibt, ob das Hinzufügen erfolgreich war
     */
    @Override
    public Result<Integer> addBot(boolean hard, String host) {
        Result<Integer> result = Server.addPlayer(host, new LobbyPlayer(botNames[random.nextInt(botNames.length)], true, hard));

        System.out.println(result);

        if (result.isSuccess()) {
            Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.PLAYER_JOINED, new LobbyMessage(host, botNames[random.nextInt(botNames.length)], true, hard)));
        }

        return result;
    }

    /**
     * Kickt einen Spieler aus der Lobby
     * @param username Name, des Nutzer, der gekickt werden soll
     * @return Ein Result, welches angibt, ob das Kicken erfolgreich war
     */
    @Override
    public Result<Integer> kick(String username, boolean isBot, boolean isHard, String host) {
        Result<Integer> result = Server.removePlayer(host, username);

        if (result.isSuccess()) {
            Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.PLAYER_LEFT, new LobbyMessage(host, username, isBot, isHard)));
        }

        return result;
    }

    /**
     * Startet das Spiel und schließt somit die Lobby
     */
    @Override
    public void startGame() {
        // TODO
    }

    /**
     * Lässt einen Nutzer, das Spiel verlassen
     *
     * @param username Name des Nutzers, der das Spiel verlassen will
     */
    @Override
    public Result<Integer> leave(String username, String host, boolean wasHost) {
        Result<Integer> result;

        if (wasHost) {
            result = Server.removeLobby(username);

            if (result.isSuccess()) {
                Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.HOST_LEFT, host));
            }
        } else {
            result = Server.removePlayer(host, username);

            if (result.isSuccess()) {
                Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.PLAYER_LEFT, new LobbyMessage(host, username, false, false)));
            }
        }

        return result;
    }

    /**
     * Lässt einen Nutzer eine Nachricht versenden
     * @param message Nachricht bestehend aus dem Host der Lobby, der eigentlichen Nachricht, einem Time-Stamp und dem Absender
     */
    @Override
    public void sendMessage(Message message) {
        Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.MESSAGE_SENT, message));
    }
}
