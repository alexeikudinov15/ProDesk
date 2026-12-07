package org.example.prodesk.projects;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.prodesk.models.Project;
import org.example.prodesk.services.ProjectService;

import java.io.IOException;

public class InviteProjectController {
    private final ProjectService projectService = new ProjectService();

    @FXML private TextField userEmailField;
    @FXML private Button backToProjectsButton;

    @FXML
    protected void addUserInProject() {
        String email = userEmailField.getText();

        Project project = new Project();
        project.setId(Project.getCurrentProject().getId());
        projectService.addUserInProject(email, project);
    }

    @FXML
    protected void backToProjects() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/prodesk/projects/details-project-view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) backToProjectsButton.getScene().getWindow();

            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
