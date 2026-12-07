package org.example.prodesk.projects;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.prodesk.models.Project;
import org.example.prodesk.services.ProjectService;

import java.io.IOException;
import java.time.LocalDate;

public class CreateProjectController {
    ProjectService projectService = new ProjectService();

    @FXML private TextField titleField;
    @FXML private TextField descriptionField;
    @FXML private DatePicker dueDatePicker;
    @FXML private Button backToProjectsButton;

    @FXML
    protected void create() {
        String title = titleField.getText();
        String description = descriptionField.getText();
        LocalDate dueDate = dueDatePicker.getValue();

        Project project = new Project();
        project.setStatusId(1);
        project.setTitle(title);
        project.setDescription(description);
        project.setDueDate(dueDate);

        projectService.createProject(project);
    }

    @FXML
    protected void backToProjects() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/prodesk/projects/projects-view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) backToProjectsButton.getScene().getWindow();

            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
