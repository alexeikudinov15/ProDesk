package org.example.prodesk.services;

import org.example.prodesk.auth.PasswordHasher;
import org.example.prodesk.database.UserDAO;
import org.example.prodesk.models.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.SQLException;

public class UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final UserDAO userDAO = new UserDAO();
    private final PasswordHasher passwordHasher = new PasswordHasher();

    public boolean checkEmailAndPassword(String email, String password) {
        String passwordHash = userDAO.selectUserPasswordHashByEmail(email);
        return passwordHasher.checkPassword(password, passwordHash);
    }

    public void setCurrentUser(String email) {
        User user = userDAO.selectUserByEmail(email);
        User.setCurrentUser(user);
    }

    public boolean checkExistsUser(String email) {
        return userDAO.checkExistsUserByEmail(email);
    }

    public boolean registerNewUser(User user, String password) {
        String hashPassword = passwordHasher.hashPassword(password);
        user.setPasswordHash(hashPassword);
        return userDAO.insertUser(user);
    }

    public boolean changeName(String name) {
        return userDAO.updateName(User.getCurrentUser(), name);
    }

    public boolean changeEmail(String email) {
        return userDAO.updateEmail(User.getCurrentUser(), email);
    }

    public boolean changePassword(String password) {
        try {
            String hashPassword = passwordHasher.hashPassword(password);
            boolean result = userDAO.updateHashPassword(User.getCurrentUser(), hashPassword);
            logger.error("Ошибка смены пароля для пользователя id={}",
                    User.getCurrentUser().getId());
            return result;
        } catch (Exception e) {
            logger.error("Ошибка смены пароля для пользователя id={}",
                    User.getCurrentUser().getId(), e);
            return false;
        }
    }
}
