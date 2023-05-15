package de.sep.gruppe04.phase10client;

import de.sep.gruppe04.phase10shared.schnittstellen.Account;
import de.sep.gruppe04.phase10shared.schnittstellen.Datum;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Date;

public class MainController {
    @FXML
    private Text date_text;
    @FXML
    private Text balance_text;
    @FXML
    private TextField value_text_box;

    Datum datum;
    Account account;

    @FXML
    public void initialize() throws RemoteException, NotBoundException {
        Registry registry = LocateRegistry.getRegistry();
        System.out.println("RMIClient: RMIregistry lokalisiert");

        String[] liste = registry.list();
        for (String i : liste) {
            System.out.println(i);
        }

        datum = (Datum) registry.lookup("Datum");
        account = (Account) registry.lookup("Account");

        Date date = datum.getTime();

        date_text.setText(date.toString());
        balance_text.setText(String.valueOf(account.deposit(0)));
    }

    @FXML
    protected void onDepositPressed() throws RemoteException {
        int value = Integer.parseInt(value_text_box.getText());
        balance_text.setText(String.valueOf(account.deposit(value)));
    }

    @FXML
    protected void onWithdrawPressed() throws RemoteException {
        int value = Integer.parseInt(value_text_box.getText());
        balance_text.setText(String.valueOf(account.withdraw(value)));
    }
}