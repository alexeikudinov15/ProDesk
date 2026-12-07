package org.example.prodesk.database;

import org.example.prodesk.models.User;

import java.sql.*;
import java.time.LocalDateTime;

public class UserDAO {
    public User selectUserByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password_hash"),
                            rs.getObject("created_at", LocalDateTime.class)
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при получении данных: " + e.getMessage());
        }

        return null;
    }

    public String selectUserPasswordHashByEmail(String email) {
        String sql = "SELECT password_hash FROM users WHERE email = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("password_hash");
                }
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при получении данных: " + e.getMessage());
        }

        return null;
    }

    public boolean checkExistsUserByEmail(String email) {
        String sql = "SELECT 1 FROM users WHERE email = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return true;
                }
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при получении данных: " + e.getMessage());
        }

        return false;
    }

    public boolean insertUser(User user) {
        String sql = "INSERT INTO users (name, email, password_hash) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getPasswordHash());

            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Данные успешно добавлены");
                return true;
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("Нарушение целостности: " + e.getMessage());
            return false;
        } catch (SQLException e) {
            System.err.println("Сбой соединения, повтор: " + e.getMessage());
            return insertUserWithRetry(user, 3);
        }

        return false;
    }

    private boolean insertUserWithRetry(User user, int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                Thread.sleep(500);
                return insertUser(user);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Ожидание прервано: " + e.getMessage());
            }
        }
        return false;
    }

    public boolean updateName(User user, String newName) {
        String sql = "UPDATE users SET name = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newName);
            pstmt.setInt(2, user.getId());

            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Данные успешно обновлены");
                return true;
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("Нарушение целостности: " + e.getMessage());
            return false;
        } catch (SQLException e) {
            System.err.println("Сбой соединения, повтор: " + e.getMessage());
            return updateNameWithRetry(user, newName, 3);
        }

        return false;
    }

    private boolean updateNameWithRetry(User user, String newName, int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                Thread.sleep(500);
                return updateName(user, newName);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Ожидание прервано: " + e.getMessage());
            }
        }
        return false;
    }

    public boolean updateEmail(User user, String newEmail) {
        String sql = "UPDATE users SET email = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newEmail);
            pstmt.setInt(2, user.getId());

            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Данные успешно обновлены");
                return true;
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("Нарушение целостности: " + e.getMessage());
            return false;
        } catch (SQLException e) {
            System.err.println("Сбой соединения, повтор: " + e.getMessage());
            return updateEmailWithRetry(user, newEmail, 3);
        }

        return false;
    }

    private boolean updateEmailWithRetry(User user, String newEmail, int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                Thread.sleep(500);
                return updateEmail(user, newEmail);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Ожидание прервано: " + e.getMessage());
            }
        }
        return false;
    }

    public boolean updateHashPassword(User user, String newHashPassword) {
        String sql = "UPDATE users SET password_hash = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newHashPassword);
            pstmt.setInt(2, user.getId());

            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Данные успешно обновлены");
                return true;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return false;
    }

    private boolean updateHashPasswordWithRetry(User user, String newHashPassword, int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                Thread.sleep(500);
                return updateHashPassword(user, newHashPassword);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Ожидание прервано: " + e.getMessage());
            }
        }
        return false;
    }
}
