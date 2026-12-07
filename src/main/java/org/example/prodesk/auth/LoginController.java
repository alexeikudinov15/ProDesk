package org.example.prodesk.auth;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.prodesk.services.UserService;

import java.io.IOException;

public class LoginController {
    private final UserService userService = new UserService();

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Button registerButton;
    @FXML private Label infoLabel;

    @FXML
    protected void login() {
        String email = emailField.getText();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()) {
            infoLabel.setText("Заполните все поля");
            return;
        }

        if (!userService.checkEmailAndPassword(email, password)) {
            infoLabel.setText("Неверная почта или пароль");
            return;
        }

        infoLabel.setText("Успешный вход");
        userService.setCurrentUser(email);
        showMainScreen();
    }

    @FXML
    protected void registration() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/prodesk/auth/register-view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) registerButton.getScene().getWindow();

            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println("Ошибка загрузки ресурсов: " + e.getMessage());
        }
    }

    @FXML
    protected void showMainScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/prodesk/projects/projects-view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) registerButton.getScene().getWindow();

            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println("Ошибка загрузки ресурсов: " + e.getMessage());
        }
    }
}
