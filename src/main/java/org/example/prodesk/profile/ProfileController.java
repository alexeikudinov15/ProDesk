package org.example.prodesk.profile;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.prodesk.models.User;
import org.example.prodesk.services.UserService;

import java.io.IOException;
import java.time.LocalDate;

public class ProfileController {
    private final UserService userService = new UserService();

    @FXML private Label nameLabel;
    @FXML private Label emailLabel;
    @FXML private Label dataRegLabel;
    @FXML private TextField newNameField;
    @FXML private TextField newEmailField;
    @FXML private Label infoLabel;

    @FXML
    public void initialize() {
        nameLabel.setText("Ваше имя: " + User.getCurrentUser().getName());
        emailLabel.setText("Ваша эл. почта: " + User.getCurrentUser().getEmail());
        dataRegLabel.setText("Дата регистрации: " + String.valueOf(User.getCurrentUser().getCreatedAt()));
    }

    @FXML
    protected void logout() {
        User.setCurrentUser(null);

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/prodesk/auth/login-view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) nameLabel.getScene().getWindow();

            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println("Ошибка загрузки ресурсов: " + e.getMessage());
        }
    }

    @FXML
    protected void changeName() {
        if(!newNameField.isVisible()) {
            newNameField.setVisible(true);
            return;
        }

        String name = newNameField.getText();
        if(userService.changeName(name)) {
            infoLabel.setText("Успешная смена имени");
            nameLabel.setText("Ваше имя: " + name);
            newNameField.setVisible(false);
        } else {
            infoLabel.setText("Ошибка смены имени");
        }
    }

    @FXML
    protected void changeEmail() {
        if(!newEmailField.isVisible()) {
            newEmailField.setVisible(true);
            return;
        }

        String email = newEmailField.getText();
        if(userService.changeEmail(email)) {
            if (userService.checkExistsUser(email)) {
                infoLabel.setText("Почта уже занята");
                return;
            }

            infoLabel.setText("Успешная смена почты");
            emailLabel.setText("Ваша эл. почта: " + email);
            newEmailField.setVisible(false);

        } else {
            infoLabel.setText("Ошибка смены почты");
        }
    }

    @FXML
    protected void changePassword() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/prodesk/profile/change-password-view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) nameLabel.getScene().getWindow();

            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println("Ошибка загрузки ресурсов: " + e.getMessage());
        }
    }
}
