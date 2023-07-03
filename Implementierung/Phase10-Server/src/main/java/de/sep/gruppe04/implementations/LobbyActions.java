package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.ILobbyActions;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.LobbyPlayer;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.queue.*;
import de.sep.gruppe04.utils.Logger;

import java.util.List;
import java.util.Random;
import java.util.logging.Level;

public class LobbyActions implements ILobbyActions {
    private final String[] botNames = new String[]{"Botty", "Wilhelm van Botingen", "Botman", "Sir Bottingham", "Botzilla", "Botimus Prime", "Botthoven", "Botta", "RoboBotnik", "Botch Skywalker", "Harry Botter"};

    private final Random random = new Random();

    /**
     * Fügt der Lobby einen Bot hinzu
     * @param hard Gibt an, ob der Bot schwer oder leicht ist
     * @return Ein Result, welches angibt, ob das Hinzufügen erfolgreich war
     */
    @Override
    public Result<Integer> addBot(boolean hard, String host) {
        String methodSource = "LobbyActions - addBot";

        String botName = generateBotName(host);

        Result<Integer> result = Server.addPlayer(host, new LobbyPlayer(botName, true, hard));

        if (result.isSuccess()) {
            Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.PLAYER_JOINED, new LobbyMessage(host, botName, true, hard)));
            Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBIES, LobbiesListenerType.NR_PLAYER_CHANGED, Server.getLobby(host)));

            Logger.log(Level.INFO, methodSource, "Bot \"" + botName + "\" wurde der Lobby von \"" + host + "\" hinzugefügt");
        } else {
            Logger.log(Level.INFO, methodSource, "Bot \"" + botName + "\" konnte der Lobby von \"" + host + "\" nicht hinzugefügt werden");
        }

        return result;
    }

    /**
     * Kickt einen Spieler aus der Lobby
     * @param username Name des Nutzers, der gekickt werden soll
     * @return Ein Result, welches angibt, ob das Kicken erfolgreich war
     */
    @Override
    public Result<Integer> kick(String username, boolean isBot, boolean isHard, String host) {
        String methodSource = "LobbyActions - kick";

        Result<Integer> result = Server.removePlayer(host, username);

        if (result.isSuccess()) {
            Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.PLAYER_LEFT, new LobbyMessage(host, username, isBot, isHard)));
            Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBIES, LobbiesListenerType.NR_PLAYER_CHANGED, Server.getLobby(host)));

            Logger.log(Level.INFO, methodSource, "Nutzer/Bot \"" + username + "\" aus Lobby von \"" + host + "\" entfernt");
        }

        Logger.log(Level.INFO, methodSource, "Nutzer/Bot \"" + username + "\" konnte nicht aus Lobby von \"" + host + "\" entfernt werden");
        return result;
    }

    /**
     * Startet das Spiel und schließt somit die Lobby
     */
    @Override
    public Result<Integer> startGame(String host) {
        String methodSource = "LobbyActions - startGame";

        Lobby lobby = Server.getLobby(host);

        if (lobby == null) {
            Logger.log(Level.INFO, methodSource, "Spiel von \"" + host + "\" konnte nicht gestartet werden, da die Lobby nicht gefunden wurde");
            return new Result<>("Lobby konnte nicht gefunden werden");
        }

        if (lobby.getPlayer().size() < 2) {
            Logger.log(Level.INFO, methodSource, "Spiel von \"" + host + "\" konnte nicht gestartet werden, da nicht genug Spieler in der Lobby sind");
            return new Result<>("Nicht genug Spieler in der Lobby, um das Spiel zu starten");
        }

        if (lobby.getPlayer().size() > 6) {
            Logger.log(Level.INFO, methodSource, "Spiel von \"" + host + "\" konnte nicht gestartet werden, da zu viele Spieler in der Lobby sind");
            return new Result<>("Zu viele Spieler in der Lobby");
        }

        Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.GAME_STARTED, host));

        // TODO: Spiel starten (ServerGameRoom erstellen, ServerGameRoom in Server hinzufügen, Lobby aus Server entfernen)

        Logger.log(Level.INFO, methodSource, "Spiel von \"" + host + "\" wurde gestartet");

        return new Result<>(0);
    }

    /**
     * Lässt einen Nutzer, das Spiel verlassen
     * @param username Name des Nutzers, der das Spiel verlassen will
     */
    @Override
    public Result<Integer> leave(String username, String host, boolean wasHost) {
        String methodSource = "LobbyActions - leave";

        Result<Integer> result;

        if (wasHost) {
            result = Server.removeLobby(username);

            if (result.isSuccess()) {
                Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.HOST_LEFT, host));
                Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBIES, LobbiesListenerType.LOBBY_CLOSED, host));

                Logger.log(Level.INFO, methodSource, "Der Host hat die Lobby von \"" + host + "\" verlassen");
            }
        } else {
            result = Server.removePlayer(host, username);

            if (result.isSuccess()) {
                Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.PLAYER_LEFT, new LobbyMessage(host, username, false, false)));
                Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBIES, LobbiesListenerType.NR_PLAYER_CHANGED, Server.getLobby(host)));

                Logger.log(Level.INFO, methodSource, "Der Nutzer \"" + username + "\" hat die Lobby von \"" + host + "\" verlassen");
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
        String methodSource = "LobbyActions - sendMessage";

        Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.MESSAGE_SENT, message));
        Logger.log(Level.INFO, methodSource, "Der Nutzer \"" + message.sender() + "\" hat eine Nachricht in die Lobby von \"" + message.host() + "\" gesendet");
    }

    /**
     * Wählt einen zufälligen, aber freien Namen für einen Bot
     * @param host Der Host der Lobby, in die der Bot hinzugefügt werden soll
     * @return Den Namen des Bots
     */
    @ExcludeFromCoverage
    private String generateBotName(String host) {
        String methodSource = "LobbyActions - generateBotName";

        String name = botNames[random.nextInt(botNames.length)];

        Lobby lobby = Server.getLobby(host);

        if (lobby != null) {
            List<LobbyPlayer> player = lobby.getPlayer();

            for (LobbyPlayer p : player) {
                if (p.username().equals(name)) {
                    return generateBotName(host);
                }
            }
        } else {
            Logger.log(Level.INFO, methodSource, "Die Lobby von \"" + host + "\" konnte nicht gefunden werden");
        }

        Logger.log(Level.INFO, methodSource, "Name des Bots ist: \"" + name + "\"");

        return name;
    }
}
