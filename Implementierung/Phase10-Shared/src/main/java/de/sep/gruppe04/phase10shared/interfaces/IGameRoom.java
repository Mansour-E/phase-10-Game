package de.sep.gruppe04.phase10shared.interfaces;

import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface IGameRoom extends Remote {
    Result<Integer> readyUp(String host) throws RemoteException;

    Result<Integer> drawCard(String host, String username, boolean fromDiscardPile) throws RemoteException;

    Result<Integer> playPhase(String host, String username, List<List<String>> cards) throws RemoteException;

    Result<Integer> dockCard(String host, String username, String cardString, String usernameToDock, boolean appendToPart1, boolean appendToFront) throws RemoteException;

    Result<Integer> discardCard(String host, String username, String cardString, String userToSkip) throws RemoteException;

    Result<Integer> leave(String host, String username) throws RemoteException;

    void sendMessage(Message message) throws RemoteException;
}
