package org.example.prodesk.projects;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.prodesk.models.Project;
import org.example.prodesk.models.User;
import org.example.prodesk.services.ProjectService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class ProjectController {
    private final ProjectService projectService = new ProjectService();

    @FXML private Button createProjectButton;
    @FXML private FlowPane projectsGrid;

    @FXML
    public void initialize() {
        loadProjects();
    }

    @FXML
    protected void createProject() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/prodesk/projects/create-project-view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) createProjectButton.getScene().getWindow();

            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    private void loadProjects() {
        try {
            projectsGrid.getChildren().clear();
            List<Project> projects = projectService.loadAllProjectsByUserId(User.getCurrentUser());

            for (Project project : projects) {
                VBox card = createCardNodeProject(project);
                projectsGrid.getChildren().add(card);
            }

        } catch(SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    private VBox createCardNodeProject(Project project) {
        VBox card = new VBox(10);
        card.getStyleClass().add("card");

        card.setMinWidth(200);
        card.setPrefWidth(200);
        card.setMinHeight(130);
        card.setPrefHeight(130);

        Label titleLabel = new Label(project.getTitle());
        titleLabel.getStyleClass().add("card-title");

        Label descLabel = new Label(project.getDescription() != null ? project.getDescription() : "Описание отсутствует");
        descLabel.getStyleClass().add("card-desc");
        descLabel.setWrapText(true);

        card.getChildren().addAll(titleLabel, descLabel);

        card.setOnMouseClicked(event -> {
            if (event.getButton() == javafx.scene.input.MouseButton.PRIMARY) {
                showProjectDetails(project);
            }
        });

        return card;
    }

    private void showProjectDetails(Project project) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/prodesk/projects/details-project-view.fxml"));
            Parent root = loader.load();

            DetailsProjectController detailsProjectController = loader.getController();
            detailsProjectController.setCurrentProject(project);

            Stage stage = (Stage) createProjectButton.getScene().getWindow();

            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    protected void showProfileView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/prodesk/profile/profile-view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) createProjectButton.getScene().getWindow();

            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
