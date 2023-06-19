package de.sep.gruppe04.phase10client.login;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10shared.interfaces.server.ILogin;
import de.sep.gruppe04.phase10shared.objects.Result;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LoginControllerTest {

    private LoginController loginController;

    @Mock
    private ILogin loginStub;

    @BeforeEach
    public void setUp() throws IOException {
        MockitoAnnotations.openMocks(this);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("login.fxml"));
        Parent root = loader.load();
        loginController = loader.getController();
        loginController.loginStub = loginStub;
        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @Test
    void initialize_shouldConnectToLogin() {
        // Act
        loginController.initialize();

        // Assert

        assertNotNull(loginController.loginStub);
    }
    @Test
    void initialize_shouldNotConnectToLogin(){
        //Act

        //when


        //Assert

        assertNull(loginController.loginStub);

    }

    @Test
    public void testLoginSuccess() throws Exception {
        // Given
        String username = "user";
        String password = "123";
        TextField usernameField = mock(TextField.class);
        PasswordField pwField = mock(PasswordField.class);
        Label errorLabel = mock(Label.class);
        when(usernameField.getText()).thenReturn(username);
        when(pwField.getText()).thenReturn(password);
        when(loginStub.login(username, password)).thenReturn(new Result<>("Valid credentials"));

        // When
        loginController.onLoginPressed();

        // Then
        verify(loginController).onLoginPressed();
        assertNull(errorLabel.getText());
        assertEquals(username, App.getCurrentUser());
        // Additional assertions or verifications as needed
    }

    @Test
    public void testLoginFailure() throws Exception {
        // Given
        String username = "invalid_user";
        String password = "invalid_password";
        TextField usernameField = mock(TextField.class);
        PasswordField pwField = mock(PasswordField.class);
        Label errorLabel = mock(Label.class);
        when(usernameField.getText()).thenReturn(username);
        when(pwField.getText()).thenReturn(password);
        when(loginStub.login(username, password)).thenReturn(new Result<>("Invalid credentials"));

        // When
        loginController.onLoginPressed();

        // Then
        verify(loginController).onLoginPressed();
        verify(errorLabel).setText("Invalid credentials");
        // Additional assertions or verifications as needed
    }

    @Test
    public void testRegisterButtonPressed() throws IOException {
        // Given
        FXMLLoader fxmlLoader = mock(FXMLLoader.class);
        Parent page = mock(Parent.class);
        when(fxmlLoader.load()).thenReturn(page);
        when(App.class.getResource("login/register.fxml")).thenReturn(getClass().getResource("login/register.fxml"));
        when(fxmlLoader.getLocation()).thenReturn(getClass().getResource("login/register.fxml"));

        // When
        loginController.onRegisterPressed();

        // Then
        verify(loginController).onRegisterPressed();
        verify(page).getScene().setRoot(page);
        // Additional assertions or verifications as needed
    }

    @Test
    public void testExitButtonPressed() {
        // Given

        // When
        loginController.onExitPressed();

        // Then
        verify(loginController).onExitPressed();
        // Additional assertions or verifications as needed
    }
}