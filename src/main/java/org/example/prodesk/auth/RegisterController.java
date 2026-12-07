package org.example.prodesk.auth;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.prodesk.models.User;
import org.example.prodesk.services.UserService;

import java.io.IOException;

public class RegisterController {
    private final UserService userService = new UserService();

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField repPasswordField;
    @FXML private Label infoLabel;
    @FXML private Button backToLoginButton;

    @FXML
    protected void backToLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/prodesk/auth/login-view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) backToLoginButton.getScene().getWindow();

            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    protected void registration() {
        String name = nameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String repPassword = repPasswordField.getText();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            infoLabel.setText("Заполните все поля");
            return;
        }

        if (password.length() < 8) {
            infoLabel.setText("Пароль должен быть больше 8 символов");
            return;
        }

        if (!password.equals(repPassword)) {
            infoLabel.setText("Пароли не совпадают");
            return;
        }

        if (userService.checkExistsUser(email)) {
            infoLabel.setText("Пользователь с такой эл. почтой уже существует");
            return;
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);

        boolean res = userService.registerNewUser(user, password);

        if (res) {
            infoLabel.setText("Успешно");
        } else {
            infoLabel.setText("Ошибка");
        }
    }
}
