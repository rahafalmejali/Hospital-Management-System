package controller;

import app.AppState;
import app.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Label;
import model.User;
import service.AuthService;
import app.SceneManager;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    private final AuthService authService = new AuthService();

    @FXML
public void goBack() {
    SceneManager.switchToDashboard();
}

@FXML
public void handleLogin() {
    try {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        User user = authService.login(username, password);
        AppState.setCurrentUser(user);

        SceneManager.switchToDashboard(); // single dashboard

    } catch (Exception e) {
        messageLabel.setText(e.getMessage());
    }
}
}