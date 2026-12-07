package org.example.prodesk.services;

import org.example.prodesk.database.ProjectDAO;
import org.example.prodesk.database.UserDAO;
import org.example.prodesk.models.Project;
import org.example.prodesk.models.ProjectMember;
import org.example.prodesk.models.User;

import java.sql.SQLException;
import java.util.List;

public class ProjectService {
    private final ProjectDAO projectDAO = new ProjectDAO();
    private final UserDAO userDAO = new UserDAO();

    public void createProject(Project project) {
        project.setStatusId(1);
        ProjectMember projectMember = new ProjectMember(User.getCurrentUser().getId(), project.getId(), 1); // 1 - это руководитель
        Integer idProject = projectDAO.insertProject(project);
        projectMember.setProjectId(idProject);
        projectDAO.insertUserInProjectMembers(projectMember);
    }

    public void addUserInProject(String email, Project project) {
        User user = userDAO.selectUserByEmail(email);
        ProjectMember projectMember = new ProjectMember(user.getId(), project.getId(), 2); // 2 - это участник

        if (projectDAO.checkExistsUserInProject(projectMember)) {
            return;
        }

        projectDAO.insertUserInProjectMembers(projectMember);
    }

    public List<Project> loadAllProjectsByUserId(User user) throws SQLException {
        return projectDAO.selectAllProjectsByUserId(user);
    }
}
