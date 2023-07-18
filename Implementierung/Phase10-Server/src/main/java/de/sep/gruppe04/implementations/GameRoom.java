package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.objects.*;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.IGameRoom;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import de.sep.gruppe04.utils.Logger;
import de.sep.gruppe04.utils.threads.*;

import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

public class GameRoom implements IGameRoom {
    @Override
    public Result<Integer> readyUp(String host) throws RemoteException {
        ServerGameRoom gameRoom = Server.getGameRoom(host);

        if (gameRoom == null) {
            return new Result<>("GameRoom nicht gefunden");
        }

        gameRoom.readyUp();

        return new Result<>(0);
    }

    /**
     * Lässt einen Nutzer eine Karte ziehen
     *
     * @param username        Nutzername, des Nutzers, der zieht
     * @param fromDiscardPile Gibt an, ob vom Ablagestapel gezogen wird
     * @return Ein Result, welches angibt, ob der Zug erfolgreich war
     */
    @Override
    public Result<Integer> drawCard(String host, String username, boolean fromDiscardPile) {
        ServerGameRoom gameRoom = Server.getGameRoom(host);

        if (gameRoom == null) {
            return new Result<>("GameRoom nicht gefunden");
        }

        Result<Player> drawResult = gameRoom.drawCard(username, fromDiscardPile);

        if (drawResult.isSuccess()) {
            DrawCardThread.draw(gameRoom, drawResult.getValue(), fromDiscardPile);
            return new Result<>(0);
        }

        return new Result<>(drawResult.getError());
    }

    /**
     * Lässt einen Nutzer eine Phase ausspielen
     *
     * @param username Nutzername, des Nutzers, der eine Phase spielt
     * @return Ein Result, welches angibt, ob der Zug erfolgreich war
     */
    @Override
    public Result<Integer> playPhase(String host, String username, List<List<String>> cards) {
        ServerGameRoom gameRoom = Server.getGameRoom(host);

        if (gameRoom == null) {
            return new Result<>("GameRoom nicht gefunden");
        }

        Result<PhaseWithUser> playPhaseResult = gameRoom.playPhase(username, convertPhaseToCardsList(cards));

        if (playPhaseResult.isSuccess()) {
            PlayPhaseThread.play(gameRoom, playPhaseResult.getValue().player(), playPhaseResult.getValue().phaseToPlay());
            return new Result<>(0);
        }

        return new Result<>(playPhaseResult.getError());
    }

    /**
     * Lässt einen Nutzer eine Karte an eine Phase anlegen
     *
     * @param username       Nutzername, des Nutzers, der eine Karte an eine Phase anlegen will
     * @param usernameToDock Nutzername, des Nutzers, an wessen Phase die Karte angelegt werden soll
     * @return Ein Result, welches angibt, ob der Zug erfolgreich war
     */
    @Override
    public Result<Integer> dockCard(String host, String username, String cardString, String usernameToDock, boolean appendToPart1, boolean appendToFront) {
        ServerGameRoom gameRoom = Server.getGameRoom(host);

        if (gameRoom == null) {
            return new Result<>("GameRoom nicht gefunden");
        }

        Result<DockWithPlayers> dockResult = gameRoom.dockCard(username, convertToCard(cardString), usernameToDock, appendToPart1, appendToFront);

        if (dockResult.isSuccess()) {
            DockCardThread.dock(gameRoom, dockResult.getValue().player(), dockResult.getValue().otherPlayer(), convertToCard(cardString), appendToPart1, appendToFront);
            return new Result<>(0);
        }

        return new Result<>(dockResult.getError());
    }

    /**
     * Lässt einen Nutzer eine Karte ablegen
     *
     * @param username Nutzername, des Nutzers, der eine Karte ablegt
     * @return Ein Result, welches angibt, ob der Zug erfolgreich war
     */
    @Override
    public Result<Integer> discardCard(String host, String username, String cardString, String userToSkip) {
        ServerGameRoom gameRoom = Server.getGameRoom(host);

        if (gameRoom == null) {
            return new Result<>("GameRoom nicht gefunden");
        }

        Result<Player> discardResult = gameRoom.discardCard(username);

        if (discardResult.isSuccess()) {
            DiscardCardThread.discard(gameRoom, discardResult.getValue(), convertToCard(cardString), userToSkip);
            return new Result<>(0);
        }

        return new Result<>(discardResult.getError());
    }

    @Override
    public Result<Integer> leave(String host, String username) {
        ServerGameRoom gameRoom = Server.getGameRoom(host);

        if (gameRoom == null) {
            return new Result<>("GameRoom nicht gefunden");
        }

        LeaveGameThread.leave(gameRoom, username);

        return new Result<>(0);
    }

    /**
     * Lässt einen Nutzer eine Nachricht versenden
     *
     * @param message Nachricht bestehend aus der eigentlichen Nachricht, einem Time-Stamp und dem Absender
     */
    @Override
    public void sendMessage(Message message) {
        String methodSource = "LobbyActions - sendMessage";

        Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, message));
        Logger.log(Level.INFO, methodSource, "Der Nutzer \"" + message.sender() + "\" hat eine Nachricht in die Lobby von \"" + message.host() + "\" gesendet");
    }

    @ExcludeFromCoverage
    private List<List<Card>> convertPhaseToCardsList(List<List<String>> stringCards) {
        List<List<Card>> cards = List.of(new ArrayList<>(), new ArrayList<>());

        for (String path : stringCards.get(0)) {
            Card card = convertToCard(path);

            if (card != null) {
                cards.get(0).add(card);
            }
        }

        for (String path : stringCards.get(1)) {
            Card card = convertToCard(path);

            if (card != null) {
                cards.get(1).add(card);
            }
        }

        return cards;
    }

    @ExcludeFromCoverage
    private Card convertToCard(String path) {
        String[] pathParts = path.split("(?<=/)");

        if (pathParts.length > 0) {
            String typePath = pathParts[0];
            String colorPath = pathParts.length > 1 ? pathParts[1] : null;
            String numberPath = pathParts.length > 2 ? pathParts[2] : null;

            return new Card(CardType.fromPath(typePath), CardColor.fromPath(colorPath), CardNumber.fromPath(numberPath));
        }

        return null;
    }


}
