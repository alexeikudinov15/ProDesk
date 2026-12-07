package org.example.prodesk.database;

import org.example.prodesk.models.*;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {
    public List<Task> selectAllTasksInProject(Project project) throws SQLException {
        List<Task> list = new ArrayList<>();
        String sql = "SELECT t.* " +
                "FROM tasks t " +
                "INNER JOIN projects p ON t.project_id = p.id " +
                "WHERE t.project_id = ?;";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setInt(1, project.getId());

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    java.sql.Date sqlDate = rs.getDate("due_date");
                    LocalDate dueDate = (sqlDate != null) ? sqlDate.toLocalDate() : null;

                    list.add(new Task(
                            rs.getInt("id"),
                            rs.getInt("project_id"),
                            rs.getInt("executor_id"),
                            rs.getInt("creator_id"),
                            rs.getInt("status_id"),
                            rs.getInt("priority_id"),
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

    public boolean insertTask(Task task) {
        String sql = "INSERT INTO tasks (project_id, executor_id, creator_id, status_id, priority_id, title, description, dueDate) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, task.getProjectId());
            pstmt.setInt(2, task.getExecutorId());
            pstmt.setInt(3, task.getCreatorId());
            pstmt.setInt(4, task.getStatusId());
            pstmt.setInt(5, task.getPriorityId());
            pstmt.setString(6, task.getTitle());

            if(task.getDescription() == null || task.getDescription().isEmpty()) {
                pstmt.setNull(7, java.sql.Types.VARCHAR);
            } else {
                pstmt.setString(7, task.getDescription());
            }

            if (task.getDueDate() == null) {
                pstmt.setNull(8, java.sql.Types.DATE);
            } else {
                pstmt.setObject(8, task.getDueDate());
            }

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
            return insertTaskWithRetry(task, 3);
        }

        return false;
    }

    private boolean insertTaskWithRetry(Task task, int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                Thread.sleep(500);
                return insertTask(task);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Ожидание прервано: " + e.getMessage());
            }
        }
        return false;
    }

    public boolean updateStatus(Task task, int newStatus) {
        String sql = "UPDATE tasks SET status_id = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, newStatus);
            pstmt.setInt(2, task.getId());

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
            return updateStatusWithRetry(task, newStatus, 3);
        }

        return false;
    }

    private boolean updateStatusWithRetry(Task task, int newStatus, int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                Thread.sleep(500);
                return updateStatus(task, newStatus);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Ожидание прервано: " + e.getMessage());
            }
        }
        return false;
    }

    public boolean insertSubtask(Subtask subtask) {
        String sql = "INSERT INTO task_subtasks (task_id, title, is_completed) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, subtask.getTaskId());
            pstmt.setString(2, subtask.getTitle());
            pstmt.setBoolean(3, subtask.isCompleted());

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
            return insertSubtaskWithRetry(subtask, 3);
        }

        return false;
    }

    private boolean insertSubtaskWithRetry(Subtask subtask, int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                Thread.sleep(500);
                return insertSubtask(subtask);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Ожидание прервано: " + e.getMessage());
            }
        }
        return false;
    }

    public boolean updateIsCompletedSubtasks(Subtask subtask, boolean newValues) {
        String sql = "UPDATE task_subtasks SET is_completed = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setBoolean(1, newValues);
            pstmt.setInt(2, subtask.getId());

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
            return updateIsCompletedSubtasksWithRetry(subtask, newValues, 3);
        }

        return false;
    }

    private boolean updateIsCompletedSubtasksWithRetry(Subtask subtask, boolean newValues, int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                Thread.sleep(500);
                return updateIsCompletedSubtasks(subtask, newValues);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Ожидание прервано: " + e.getMessage());
            }
        }
        return false;
    }

    public boolean insertComment(Comment comment) {
        String sql = "INSERT INTO task_comments (task_id, user_id, text) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, comment.getTaskId());
            pstmt.setInt(2, comment.getUserId());
            pstmt.setString(3, comment.getText());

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
            return insertCommentWithRetry(comment, 3);
        }

        return false;
    }

    private boolean insertCommentWithRetry(Comment comment, int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                Thread.sleep(500);
                return insertComment(comment);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Ожидание прервано: " + e.getMessage());
            }
        }
        return false;
    }
}
