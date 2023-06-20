package de.sep.gruppe04.phase10client.login;

import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class RegisterControllerTest {

    private static TextField mockText;
    private static PasswordField mockPWF;
    private static PasswordField mockPWF2;
    private static Label mockLabel;
    private static RegisterController testController;


    @BeforeAll
    public static void setup() {
        mockText = mock(TextField.class);
        mockPWF = mock(PasswordField.class);
        mockPWF2 = mock(PasswordField.class);
        mockLabel = mock(Label.class);
        testController = new RegisterController();
    }

    @Test
    void onRegisterPressedFail() {
        when(mockPWF.getText()).thenReturn("test");
        when(mockPWF2.getText()).thenReturn("test2");
        testController.onRegisterPressed();
        verify(mockLabel).setText("Deine eingegeben Passwörter stimmen nicht überein");
    }

    @Test
    void onRegisterPressedSuccess() {

    }
}