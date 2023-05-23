package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;

public interface IAccount extends Remote {
    Result delete (String username);

    Result stats(String username);
}
