package de.sep.gruppe04.phase10shared.interfaces;

import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ILobbyActions extends Remote {
    Result<Integer> addBot(boolean hard, String host) throws RemoteException;

    Result<Integer> kick(String username, boolean isBot, boolean isHard, String host) throws RemoteException;

    Result<Integer> startGame(String host) throws RemoteException;

    Result<Integer> leave(String username, String host, boolean wasHost) throws RemoteException;

    void sendMessage(Message message) throws RemoteException;
}
