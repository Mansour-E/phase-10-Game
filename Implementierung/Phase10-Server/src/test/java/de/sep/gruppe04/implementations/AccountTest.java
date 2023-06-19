package de.sep.gruppe04.implementations;

import de.sep.gruppe04.database.DBPlayerManager;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.Stat;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.io.File;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AccountTest {

    private static MockedStatic<DBPlayerManager> dbPlayerManagerMock;

    private static Account account;

    @BeforeAll
    public static void setup(){

        dbPlayerManagerMock = mockStatic(DBPlayerManager.class);

        account = new Account();
    }


    @Test
    void deleteWorks() {
        System.out.println(new File("").getAbsolutePath());
        dbPlayerManagerMock.when(() -> DBPlayerManager.deleteUser("username")).thenReturn(true);

        assertTrue(account.delete("username"));
    }

    @Test
    void deleteDoesNotWork(){
        dbPlayerManagerMock.when(() -> DBPlayerManager.deleteUser("noUsername")).thenReturn(false);

        assertFalse(account.delete("noUsername"));

    }

    @Test
    void stats() {
        List<String> statList = Arrays.asList("100", "3");
        Stat stat = new Stat(1,2,3,0.5,"15s");
        Result<Stat> resultStats = new Result<>(stat);
        dbPlayerManagerMock.when(() -> DBPlayerManager.getStats("username")).thenReturn(resultStats);

        assertEquals(account.stats("username"), resultStats);
    }
}