package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.interfaces.client.IGameRoomListener;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IGameRoom extends Remote {
    void register(IGameRoomListener listener) throws RemoteException;

    Result<Integer> drawCard(String username, boolean fromDiscardPile) throws RemoteException;

    Result<Integer> playPhase(String username) throws RemoteException;

    Result<Integer> dockCard(String username, String usernameToDock) throws RemoteException;

    Result<Integer> discardCard(String username) throws RemoteException;

    Result<Integer> sendMessage(Message message) throws RemoteException;
}
