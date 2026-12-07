package org.example.prodesk.database;

import org.example.prodesk.models.Project;
import org.example.prodesk.models.ProjectMember;
import org.example.prodesk.models.User;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ProjectDAO {
    public boolean checkExistsUserInProject(ProjectMember projectMember) {
        String sql = "SELECT 1 FROM project_members WHERE user_id = ? AND project_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, projectMember.getUserId());
            pstmt.setInt(2, projectMember.getProjectId());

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

    public Integer insertProject(Project project) {
        String sql = "INSERT INTO projects (status_id, title, description, due_date) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, project.getStatusId());
            pstmt.setString(2, project.getTitle());

            if(project.getDescription() == null || project.getDescription().isEmpty()) {
                pstmt.setNull(3, java.sql.Types.VARCHAR);
            } else {
                pstmt.setString(3, project.getDescription());
            }

            if (project.getDueDate() == null) {
                pstmt.setNull(4, java.sql.Types.DATE);
            } else {
                pstmt.setObject(4, project.getDueDate());
            }

            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                // Получение сгенерированных ключей через ResultSet
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        // Возвращение ID
                        return generatedKeys.getInt(1);
                    }
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("Нарушение целостности: " + e.getMessage());
            return null;
        } catch (SQLException e) {
            System.err.println("Сбой соединения, повтор: " + e.getMessage());
            return insertProjectWithRetry(project, 3);
        }

        return null;
    }

    private Integer insertProjectWithRetry(Project project, int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                Thread.sleep(500);
                return insertProject(project);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Ожидание прервано: " + e.getMessage());
            }
        }
        return null;
    }

    public boolean insertUserInProjectMembers(ProjectMember projectMember) {
        String sql = "INSERT INTO project_members (user_id, project_id, project_role_id) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, projectMember.getUserId());
            pstmt.setInt(2, projectMember.getProjectId());
            pstmt.setInt(3, projectMember.getProjectRoleId());

            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Данные успешно добавлены");
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("Нарушение целостности: " + e.getMessage());
            return false;
        } catch (SQLException e) {
            System.err.println("Сбой соединения, повтор: " + e.getMessage());
            return insertUserInProjectMembersWithRetry(projectMember, 3);
        }

        return false;
    }

    private boolean insertUserInProjectMembersWithRetry(ProjectMember projectMember, int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                Thread.sleep(500);
                return insertUserInProjectMembers(projectMember);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Ожидание прервано: " + e.getMessage());
            }
        }
        return false;
    }

    public List<Project> selectAllProjectsByUserId(User user) throws SQLException {
        List<Project> list = new ArrayList<>();
        String sql = "SELECT p.* " +
                     "FROM projects p " +
                     "INNER JOIN project_members pm ON p.id = pm.project_id " +
                     "WHERE pm.user_id = ?;";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setInt(1, user.getId());

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    java.sql.Date sqlDate = rs.getDate("due_date");
                    LocalDate dueDate = (sqlDate != null) ? sqlDate.toLocalDate() : null;

                    list.add(new Project(
                            rs.getInt("id"),
                            rs.getInt("status_id"),
                            rs.getString("title"),
                            rs.getString("description"),
                            dueDate,
                            rs.getObject("created_at", LocalDateTime.class)
                    ));
                }
            }
        }

        return list;
    }

    public List<User> selectAllUsersInProject(Project project) throws SQLException {
        List<User> list = new ArrayList<>();
        String sql = "SELECT u.id, u.name, u.email, u.created_at " +
                     "FROM users u " +
                     "INNER JOIN project_members pm ON u.id = pm.user_id " +
                     "WHERE pm.project_id = ?;";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setInt(1, project.getId());

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(new User(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getObject("created_at", LocalDateTime.class)
                    ));
                }
            }
        }

        return list;
    }
}
