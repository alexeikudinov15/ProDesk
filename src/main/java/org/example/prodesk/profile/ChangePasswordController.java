package org.example.prodesk.profile;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.prodesk.models.User;
import org.example.prodesk.services.UserService;

import java.io.IOException;

public class ChangePasswordController {
    private final UserService userService = new UserService();

    @FXML private PasswordField oldPasswordField;
    @FXML private PasswordField newPasswordField;
    @FXML private PasswordField repNewPasswordField;
    @FXML private Label infoLabel;

    @FXML
    protected void changePassword() {
        String oldPassword = oldPasswordField.getText();
        String newPassword = newPasswordField.getText();
        String repNewPassword = repNewPasswordField.getText();

        if(oldPassword.isEmpty() || newPassword.isEmpty() || repNewPassword.isEmpty()) {
            infoLabel.setText("Заполните все поля");
            return;
        }

        if (newPassword.length() < 8) {
            infoLabel.setText("Пароль должен быть больше 8 символов");
            return;
        }

        if(!newPassword.equals(repNewPassword)) {
            infoLabel.setText("Пароли не совпадают");
            return;
        }

        if (!userService.checkEmailAndPassword(User.getCurrentUser().getEmail(), oldPassword)) {
            infoLabel.setText("Неверный старый пароль");
            return;
        }

        if(userService.changePassword(newPassword)) {
            infoLabel.setText("Успешная смена пароля");
        } else {
            infoLabel.setText("Ошибка");
        }
    }

    @FXML
    protected void backToProjects() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/prodesk/projects/projects-view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) oldPasswordField.getScene().getWindow();

            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
