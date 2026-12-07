package org.example.prodesk.projects;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.example.prodesk.models.Project;

import java.io.IOException;

public class DetailsProjectController {
    @FXML private Label titleLabel;
    @FXML private Button inviteProjectButton;

    @FXML
    protected void showKanbanBoard() {
        // Дальше выборка всех задач и показ канбан доски
    }

    @FXML
    protected void inviteProject() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/prodesk/projects/invite-project-view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) inviteProjectButton.getScene().getWindow();

            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    protected void backToProjects() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/prodesk/projects/projects-view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) inviteProjectButton.getScene().getWindow();

            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    public void setCurrentProject(Project project) {
        Project.setCurrentProject(project);
        titleLabel.setText(project.getTitle());
    }
}
